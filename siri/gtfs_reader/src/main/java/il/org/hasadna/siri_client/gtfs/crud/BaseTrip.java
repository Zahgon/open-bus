package il.org.hasadna.siri_client.gtfs.crud;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * @author Aviv Sela
 */
public final class BaseTrip implements Trip {

    final private String routeId;

    final private ServiceId serviceId;

    final private String tripId;

    final private String tripHeadsign;

    final private int directionId;

    final private int shapeId;

    /**
     * Parse a standard CSV line into Trip object
     *
     * @param csvRow
     * @return Trip object
     */
    public static BaseTrip parse(String csvRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BaseTrip(String routeId, ServiceId serviceId, String tripId, String tripHeadsign, int directionId, int shapeId) {
        super();
        this.routeId = routeId;
        this.serviceId = serviceId;
        this.tripId = tripId;
        this.tripHeadsign = tripHeadsign;
        this.directionId = directionId;
        this.shapeId = shapeId;
    }

    @Override
    public String getRouteId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public ServiceId getServiceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTripId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getTripHeadsign() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getDirectionId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getShapeId() {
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
