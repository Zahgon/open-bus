package il.org.hasadna.siri_client.gtfs.crud;

import java.util.Arrays;
import java.util.Iterator;

public class BaseStop implements Stop {

    int stopId;

    int stopCode;

    String stopName;

    String stopDesc;

    double stopLat;

    double stopLon;

    int locationType;

    int parentStation;

    int zoneId;

    static Stop Parse(String csvRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private static int strToInt(String str) {
        return str.isEmpty() ? 0 : Integer.valueOf(str);
    }

    public BaseStop(int stopId, int stopCode, String stopName, String stopDesc, double stopLat, double stopLon, int locationType, int parentStation, int zoneId) {
        super();
        this.stopId = stopId;
        this.stopCode = stopCode;
        this.stopName = stopName;
        this.stopDesc = stopDesc;
        this.stopLat = stopLat;
        this.stopLon = stopLon;
        this.locationType = locationType;
        this.parentStation = parentStation;
        this.zoneId = zoneId;
    }

    @Override
    public int getStopId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getStopCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getStopName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getStopDesc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getStopLat() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public double getStopLon() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getLocationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getParentStation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public int getZoneId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
