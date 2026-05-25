package org.hasadna.bus.service.gtfs;

import org.hasadna.bus.entity.gtfs.Route;
import org.hasadna.bus.entity.gtfs.Stop;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;
import java.util.List;
import java.util.Optional;

@Component
@Profile("notUsed")
public class ReadRoutesFileLeanImpl implements ReadRoutesFile {

    @Override
    public Route findRouteById(String routeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<String> findLastStopCodeByRouteId(String routeId, boolean shortProcessing) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public DepartureTimes findDeparturesByRouteId(String routeId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public List<Route> findRouteByPublishedName(String linePublishedName, Optional<String> cityInRouteName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stop findStopByCode(String stopCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Stop findStopById(String stopId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
