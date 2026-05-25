package org.hasadna.bus.service;

import com.fasterxml.jackson.core.util.DefaultPrettyPrinter;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.ObjectWriter;
import org.hasadna.bus.entity.GetStopMonitoringServiceResponse;
import org.hasadna.bus.service.gtfs.DepartureTimes;
import org.hasadna.bus.service.gtfs.ReadMakatFileImpl;
import org.hasadna.bus.service.gtfs.ReadRoutesFile;
import org.hasadna.bus.util.DateTimeUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;
import javax.annotation.PostConstruct;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import static org.hasadna.bus.util.DateTimeUtils.*;
import static org.hasadna.bus.util.DateTimeUtils.addMinutesStopAtMidnight;

@Component
public class ScheduleRetrieval {

    protected final Logger logger = LoggerFactory.getLogger(ScheduleRetrieval.class);

    @Value("${scheduler.default.interval.between.executions.minutes:3}")
    private int defaultTimeBetweenExecutionsOfSameCommandInMinutes;

    @Value("${scheduler.enable:true}")
    boolean schedulerEnable;

    @Value("${scheduler.inactive.routes.mechanism.enabled:true}")
    boolean schedulerInactiveMechanismEnabled;

    @Value("${scheduler.data.file:/home/evyatar/logs/siri.schedule.json}")
    private String dataFileFullPath;

    @Autowired
    SiriConsumeService siriConsumeService;

    @Autowired
    SiriProcessService siriProcessService;

    @Autowired
    SortedQueue queue;

    @Autowired
    ReadRoutesFile makatFile;

    // a switch that enables other methods to signify that we need a reRead of schedule files
    private AtomicBoolean requireReRead = new AtomicBoolean(false);

    @PostConstruct
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // return true - means do NOT change nextExecution
    //   false - means you should change nextExecution to 30 seconds before first departure
    private boolean checkNecessityOfThisSchedulingUntilFirstDeparture(Command c, LocalDateTime currentTime, boolean disabled) {
        DayOfWeek today = currentTime.getDayOfWeek();
        if (!CollectionUtils.isEmpty(c.weeklyDepartureTimes) && c.weeklyDepartureTimes.containsKey(today) && !c.weeklyDepartureTimes.get(today).isEmpty()) {
            String firstDeparture = c.weeklyDepartureTimes.get(today).get(0);
            LocalDateTime timeOfFirstDeparture = toLocalTime(firstDeparture, currentTime);
            // we postpone until first departure, but ONLY after 1AM !!
            // (this is because until 1AM we still have services from yesterday that we want to track)
            if (currentTime.getHour() > 0) {
                // ugly, will be replaced soon
                if (timeOfFirstDeparture.isAfter(currentTime.plusMinutes(30))) {
                    // timeOfFirstDeparture is more than 30 minutes from now
                    // set nextExecution to 30 minutes before firstDeparture
                    LocalDateTime nextExecution = timeOfFirstDeparture.minusMinutes(30);
                    logger.info("route {} - postpone next execution to {}, firstDeparture only at {}", c.lineRef, nextExecution, timeOfFirstDeparture);
                    //notNeeded
                    return disabled;
                } else {
                    if (timeOfFirstDeparture.isBefore(currentTime)) {
                        logger.debug("route {} - not postponed! next execution {}, firstDeparture was at {}", c.lineRef, c.nextExecution, timeOfFirstDeparture);
                    } else {
                        logger.debug("route {} - not postponed! next execution {}, firstDeparture is expected in less than 30 minutes at {}", c.lineRef, c.nextExecution, timeOfFirstDeparture);
                    }
                }
            } else {
                logger.debug("route {} - not postponed! hoer is before 1:00 AM. next execution {}, firstDeparture at {}", c.lineRef, c.nextExecution, timeOfFirstDeparture);
            }
        }
        return true;
    }

    // return false means - we should unschedule this command for the rest of the day
    // return true means - keep it scheduled
    private boolean checkNecessityOfThisSchedulingForRestOfToday(Command c, LocalDateTime currentTime, boolean disabled) {
        if (!c.isActive) {
            return true;
        }
        DayOfWeek today = currentTime.getDayOfWeek();
        if (!CollectionUtils.isEmpty(c.weeklyDepartureTimes) && c.weeklyDepartureTimes.containsKey(today) && !c.weeklyDepartureTimes.get(today).isEmpty()) {
            String firstDeparture = c.weeklyDepartureTimes.get(today).get(0);
            LocalDateTime timeOfFirstDeparture = toLocalTime(firstDeparture, currentTime);
            // if we passed last arrival, we postpone until end of the day
            String lastDeparture = c.weeklyDepartureTimes.get(today).get(c.weeklyDepartureTimes.get(today).size() - 1);
            LocalDateTime timeOfLastDeparture = toLocalTime(lastDeparture, currentTime);
            String lastArrivalStr = "23:59";
            if (c.lastArrivalTimes != null) {
                lastArrivalStr = c.lastArrivalTimes.getOrDefault(today, "23:59");
            }
            if (lastArrivalStr.compareTo("23:59") > 0)
                lastArrivalStr = "23:59";
            LocalDateTime lastArrival = toLocalTime(lastArrivalStr, currentTime);
            if (currentTime.isAfter(timeOfLastDeparture)) {
                if (currentTime.isAfter(lastArrival.plusMinutes(30))) {
                    //now is more than 30 minutes after planned last arrival - stopQuerying
                    LocalDateTime nextExecution = LocalTime.of(23, 45).atDate(currentTime.toLocalDate());
                    logger.info("route {} - postpone next execution to {}, last Arrival was at {}", c.lineRef, nextExecution, lastArrival);
                    //notNeeded
                    return disabled;
                } else {
                    logger.debug("route {} - not postponed! next execution {}, lastDeparture was at {}, expecting last arrival at {}", c.lineRef, c.nextExecution, timeOfLastDeparture, lastArrival);
                }
            } else {
                logger.debug("route {} - not postponed! next execution {}, lastDeparture expected at {}", c.lineRef, c.nextExecution, timeOfLastDeparture);
            }
            List<LocalTime[]> activeRanges = calculateActiveRanges(c.weeklyDepartureTimes, today, c.lastArrivalTimes);
            logger.info("route {}, active range (currently not usable): {}", c.lineRef, displayActiveRanges(activeRanges));
        } else {
            logger.debug("route {} - not postponed! next execution {}, weekly departure times unknown", c.lineRef, c.nextExecution);
        }
        // keep scheduling
        return true;
    }

    private String displayActiveRanges(List<LocalTime[]> activeRanges) {
        String s = "";
        for (LocalTime[] item : activeRanges) {
            s = s + timeAsStr(item[0]) + "-" + timeAsStr(item[1]) + "  ";
        }
        return "[" + s + "]";
    }

    public ValidationResults validateScheduling(List<Command> data, LocalDateTime currentTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public class ValidationResults {

        public List<Command> delayTillFirstDeparture;

        public List<Command> notNeeded;

        private ValidationResults() {
        }

        public ValidationResults(List<Command> delayTillFirstDeparture, List<Command> notNeeded) {
            this.delayTillFirstDeparture = delayTillFirstDeparture;
            this.notNeeded = notNeeded;
        }
    }

    private LocalDateTime toLocalTime(String departureTime, LocalDateTime currentTime) {
        try {
            String depTimeHourMinute = departureTime.substring(0, 5);
            if (depTimeHourMinute.compareTo("23:59") > 0) {
                depTimeHourMinute = "23:59";
            }
            return LocalTime.parse(depTimeHourMinute, DateTimeFormatter.ofPattern("HH:mm")).atDate(currentTime.toLocalDate());
        } catch (DateTimeParseException ex) {
            return LocalTime.of(23, 59).atDate(currentTime.toLocalDate());
        }
    }

    private boolean nextExecutionBefore2330(Command c) {
        return (c.nextExecution != null) && c.nextExecution.toLocalTime().isBefore(LocalTime.of(23, 30));
    }

    public void write() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Command> readSchedulingDataAllFiles(String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<Command> unifyAllLists(List<List<Command>> all) {
        List<Command> list = new ArrayList<>();
        for (List<Command> each : all) {
            list.addAll(each);
        }
        return list;
    }

    // assume the pattern is always prefix*suffix
    private boolean match(final String name, final String pattern) {
        String prefix = pattern.split("\\*")[0];
        String suffix = pattern.split("\\*")[1];
        return name.startsWith(prefix) && name.endsWith(suffix);
    }

    public List<Command> readSchedulingData(String dataFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addScheduled(String stopCode, String previewInterval, String lineRef, int maxStopVisits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addScheduled(String stopCode, String previewInterval, String lineRef, int maxStopVisits, int plusSeconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public int removeScheduled(String lineRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> findAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> findActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // every 5 minutes.
    @Scheduled(fixedRate = 300000)
    @Async
    public void updateSchedulingDataPeriodically() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * This method will execute every 50 ms.
     * It can execute in one of ${pool.http.retrieve.core.pool.size} threads.
     * If execution does not complete after 50 ms, the next execution will
     * happen in a different thread (if there is an available thread in the pool)
     *
     * Inside, the method takes the next task from the queue, and executes it
     * (but only if its "nextExecution" time has passed).
     * Before executing, it adds the same task again to the queue (with an updated
     * date for next execution)
     */
    // every 10 ms. ==> max throughput 3000 per minute
    @Scheduled(fixedRate = 10)
    @Async("http-retrieve")
    public void retrieveCommandPeriodically() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String status() {
        int activeRoutes = queue.showActive().size();
        int totalRoutes = queue.size();
        String status = "Queue contains " + totalRoutes + " routes. " + activeRoutes + " of them are active.";
        return status;
    }

    // removing all entries, read again everything from schedule files
    // expect 4-10 seconds delay
    public void reReadSchedulingAndReplace() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void addDepartures(List<Command> allScheduledCommands, LocalDate date) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<LocalTime[]> calculateActiveRanges(Map<DayOfWeek, List<String>> departures, DayOfWeek dayOfWeek, Map<DayOfWeek, String> lastArrivals) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
