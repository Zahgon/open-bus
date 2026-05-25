package il.org.hasadna.siri_client.gtfs.crud;

import java.util.Arrays;
import java.util.Iterator;

/**
 * @author Aviv Sela
 */
public final class BaseStopTime implements StopTime {

    private final String tripId;

    private final String arrivalTime;

    private final String departureTime;

    private final int stopId;

    private final int stopSequence;

    private final int pickupType;

    private final int dropOffType;

    private final int shapeDistTraveled;

    private static int strToInt(String str) {
        return str.isEmpty() ? 0 : Integer.valueOf(str);
    }

    /**
     * Parse a standard CSV line into StopTime object
     *
     * @param csvRow
     * @return StopTime object
     */
    public static BaseStopTime parse(String csvRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BaseStopTime(String tripId, String arrivalTime, String departureTime, int stopId, int stopSequence, int pickupType, int dropOffType, int shapeDistTraveled) {
        this.tripId = tripId;
        this.arrivalTime = arrivalTime;
        this.departureTime = departureTime;
        this.stopId = stopId;
        this.stopSequence = stopSequence;
        this.pickupType = pickupType;
        this.dropOffType = dropOffType;
        this.shapeDistTraveled = shapeDistTraveled;
    }

    @Override
    public String getTripId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getArrivalTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getDepartureTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getStopId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getStopSequence() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getPickupType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDropOffType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getShapeDistTraveled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int hashCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean equals(Object obj) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
