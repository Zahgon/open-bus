package org.hasadna.openbus.siri_retriever.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.Clock;
import java.time.DayOfWeek;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

//import static org.hasadna.bus.util.DateTimeUtils.DEFAULT_CLOCK;
@JsonIgnoreProperties(ignoreUnknown = true)
public class Command {

    public String description = "";

    public String makat = "";

    public String stopCode;

    public String lineShortName = "";

    public String previewInterval;

    public String lineRef;

    public int maxStopVisits;

    @JsonIgnore
    public LocalDateTime nextExecution;

    @JsonIgnore
    public boolean isActive = true;

    public int executeEvery;

    public List<LocalTime[]> activeRanges;

    public Map<DayOfWeek, List<String>> weeklyDepartureTimes;

    public Map<DayOfWeek, String> lastArrivalTimes;

    // backward compatibility for previous json schema
    @JsonIgnore
    public List<String> departureTimes;

    public static Clock DEFAULT_CLOCK = Clock.systemDefaultZone();

    public Command() {
    }

    public Command(String stopCode) {
        this.stopCode = stopCode;
    }

    public Command(String stopCode, String previewInterval, String lineRef, int maxStopVisits, int executeEvery, String description) {
        this(stopCode, previewInterval, lineRef, maxStopVisits, LocalDateTime.now(DEFAULT_CLOCK), executeEvery, description, new HashMap<>(), new HashMap<>());
    }

    public Command(String stopCode, String previewInterval, String lineRef, int maxStopVisits, LocalDateTime nextExecution, int executeEvery) {
        this(stopCode, previewInterval, lineRef, maxStopVisits, nextExecution, executeEvery, "", new HashMap<>(), new HashMap<>());
    }

    public Command(String stopCode, String previewInterval, String lineRef, int maxStopVisits, LocalDateTime nextExecution, int executeEvery, String description, Map<DayOfWeek, List<String>> weeklyDepartureTimes, Map<DayOfWeek, String> lastArrivalTimes) {
        this.stopCode = stopCode;
        this.previewInterval = previewInterval;
        this.lineRef = lineRef;
        this.maxStopVisits = maxStopVisits;
        this.nextExecution = nextExecution;
        this.executeEvery = executeEvery;
        this.description = description;
        this.weeklyDepartureTimes = weeklyDepartureTimes;
        this.lastArrivalTimes = lastArrivalTimes;
    }

    Command myClone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object o) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
