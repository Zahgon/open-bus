package il.org.hasadna.siri_client.gtfs.crud;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/**
 * @author Evyatar Kafkafi
 */
public class BaseRoute implements Route {

    private String routeId;

    private String agencyId;

    private String routeShortName;

    private String routeLongName;

    private String routeDesc;

    public static BaseRoute parse(String csvRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BaseRoute(String rRouteId, String agencyId, String routeShortName, String routeLongName, String routeDesc) {
        this.routeId = rRouteId;
        this.agencyId = agencyId;
        this.routeShortName = routeShortName;
        this.routeLongName = routeLongName;
        this.routeDesc = routeDesc;
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRouteId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getAgencyId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRouteShortName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRouteLongName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getRouteDesc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
