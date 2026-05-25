package il.org.hasadna.siri_client.gtfs.analysis;

import java.util.Objects;
import il.org.hasadna.siri_client.gtfs.crud.Calendar;
import il.org.hasadna.siri_client.gtfs.crud.Stop;
import il.org.hasadna.siri_client.gtfs.crud.StopTime;
import il.org.hasadna.siri_client.gtfs.crud.Trip;

public final class GtfsRecord {

    final private Trip trip;

    final private Calendar calendar;

    final private StopTime firstStopTime;

    final private Stop firstStop;

    final private StopTime lastStopTime;

    final private Stop lastStop;

    GtfsRecord(Trip trip, Calendar calendar, StopTime firstStopTime, Stop firstStop, StopTime lastStopTime, Stop lastStop) {
        this.trip = Objects.requireNonNull(trip);
        this.calendar = Objects.requireNonNull(calendar);
        this.firstStopTime = Objects.requireNonNull(firstStopTime);
        this.firstStop = Objects.requireNonNull(firstStop);
        this.lastStopTime = Objects.requireNonNull(lastStopTime);
        this.lastStop = Objects.requireNonNull(lastStop);
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Trip getTrip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Calendar getCalendar() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StopTime getFirstStopTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stop getFirstStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public StopTime getLastStopTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stop getLastStop() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
