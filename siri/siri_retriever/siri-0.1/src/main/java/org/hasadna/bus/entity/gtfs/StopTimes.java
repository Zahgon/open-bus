package org.hasadna.bus.entity.gtfs;

public class StopTimes {

    public String stopId;

    public int stopSequence;

    public String tripId;

    public String arrivalTime;

    public String departureTime;

    public String pickupType;

    public String dropOffType;

    public String shapeDistTraveled;

    public StopTimes(String tripId, String arrivalTime, String departureTime, String stopId, int stopSequence, String pickupType, String dropOffType, String shapeDistTraveled) {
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
