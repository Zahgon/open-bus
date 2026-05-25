package org.hasadna.bus.service;

import io.micrometer.core.instrument.Tags;
import io.micrometer.datadog.DatadogMeterRegistry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;
import static org.hasadna.bus.util.DateTimeUtils.*;
import javax.annotation.PostConstruct;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.function.Function;
import java.util.stream.Collectors;

@Component
public class SortedQueue {

    protected final Logger logger = LoggerFactory.getLogger(SortedQueue.class);

    @Autowired
    private DatadogMeterRegistry registry;

    @PostConstruct
    public void init() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void put(Command command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command peek() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Command takeFromQueue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // beware! this operation takes O(n) and is not accurate
    int size() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    boolean isEmpty() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Command[] getAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void delayNextExecution(final List<String> delayTillFirstDeparture) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private int addBackToQueue(List<Command> updatedNextExecution) {
        int count = 0;
        for (Command c : updatedNextExecution) {
            try {
                boolean result = queue.offer(c);
                if (!result) {
                    logger.error("could not re-add to queue route id {}. To add it back you should call /schedules/read/all", c.lineRef);
                } else {
                    count = count + 1;
                }
            } catch (Exception ex) {
                logger.trace("absorbing exception during queue offer of route id {}. Check if it is in the Queue. If not, initiate re-read", c.lineRef);
                logger.trace("absorbing", ex);
            }
        }
        return count;
    }

    public void stopQueryingToday(final List<String> notNeededTillTomorrow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<String> showAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // active schedules are schedules that were not re-scheduled to 23:45
    public List<String> showActive() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Command> getAllSchedules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    List<Command> removeByLineRef(String lineRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Beware! This operation will delete all schedulings from the queue!!
     * Are you sure this is what you intended?
     */
    public void removeAll() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Queue<Command> queue = new PriorityBlockingQueue<>(1000, (c1, c2) -> c1.nextExecution.isBefore(c2.nextExecution) ? -1 : 1);
}
