package org.hasadna.bus.util;

import org.hasadna.bus.service.ScheduleRetrieval;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DateTimeUtils {

    private static final Logger logger = LoggerFactory.getLogger(DateTimeUtils.class);

    public static Clock DEFAULT_CLOCK = Clock.systemDefaultZone();

    // for Debugging in dev env, you can use this to simulate a different date-time then the current time
    //public static Clock DEFAULT_CLOCK = Clock.offset( Clock.systemDefaultZone(), Duration.ofDays(-2));
    public static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm");

    public static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    public static final String START_OF_DAY = "00:00";

    public static final String END_OF_DAY = "23:59";

    public static final LocalTime END_OF_DAY_AS_TIME = toTime(END_OF_DAY);

    public static LocalDateTime toDateTime(String hourAsStr, LocalDate atDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime fixTimeStrAfterMidnight(String hourAsStr, LocalDate atDate) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String upperBoundTimeStrAfterMidnight(String hourAsStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDateTime toDateTime(String hourAsStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * return the specified time as a LocalTime type
     * if hourAsStr is greater than "23:59" (e.g 24:05"), return "23:59"
     * @param hourAsStr
     * @return
     */
    public static LocalTime toTime(String hourAsStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate toDate(String dateStr) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String timeAsStr(LocalTime time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String timeAsStr(final LocalDateTime dateTime) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // "21:05" plus 30 will be "21:35"
    // "23:15" plus 50 will be "23:59"
    public static String addMinutesStopAtMidnight(String timeAsStr, int minutesToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String addMinutesStopAtMidnight(LocalTime time, int minutesToAdd) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String subtractMinutesStopAtMidnight(String timeAsStr, int minutesToSubtruct) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<LocalTime[]> listOfRanges(String start, String end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<LocalTime[]> listOfRanges(LocalTime start, LocalTime end) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // changes the list that was given as the argument to be sorted
    public static void sortTimesInTheSameList(List<String> times) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> sorted(List<String> list) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int intervalInHoursRoundedUp(String rangeOpen, String rangeClose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int intervalInHoursRoundedUp(LocalTime rangeOpen, LocalTime rangeClose) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
