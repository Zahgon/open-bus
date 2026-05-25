package il.org.hasadna.siri_client.gtfs.analysis;

import java.io.IOException;
import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import il.org.hasadna.siri_client.gtfs.crud.*;
import il.org.hasadna.siri_client.gtfs.crud.Calendar;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class GtfsDataManipulations {

    private static Logger logger = LoggerFactory.getLogger(GtfsDataManipulations.class);

    private GtfsCrud gtfsCrud;

    private Map<ServiceId, Calendar> calendars;

    private Map<String, Trip> trips;

    private Map<String, List<StopTime>> stopTimes;

    private Map<Integer, Stop> stops;

    private Map<String, Route> routes;

    Map<ServiceId, Calendar> getCalendars() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, Trip> getTrips() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<String, List<StopTime>> getStopTimes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Map<Integer, Stop> getStops() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GtfsCrud getGtfsCrud() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Map<String, Route> getRoutes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public GtfsDataManipulations(GtfsCrud gtfsCrud) {
        this.gtfsCrud = gtfsCrud;
    }

    /**
     * find calendars that active in a given date. The method check that the given
     * date is between the start date and end date of the calendar and that the
     * given date day of week is present in the calendar
     *
     * @param date
     * @return collection of relevant calendars
     * @throws IOException
     *             if an I/O error occurs while reading the calendars file
     */
    Collection<Calendar> filterCalendars(LocalDate date) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Collection<Trip> filterTrips(Set<ServiceId> serviceIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Collection<StopTime> filterStopTimes(Set<String> tripIds) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Collection<Stop> filterStops(Set<Integer> stopIDs) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    void filterGtfs(LocalDate date) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private Map<String, Route> filterRoutes(Map<String, Trip> trips) throws IOException {
        Set<String> routesOfTrips = trips.values().stream().map(tr -> tr.getRouteId()).collect(Collectors.toSet());
        Map<String, Route> routesByRouteId = getGtfsCrud().getRoutes().filter(r -> routesOfTrips.contains(r.getRouteId())).collect(Collectors.toMap(Route::getRouteId, r -> r));
        return routesByRouteId;
    }

    public Collection<GtfsRecord> combine(LocalDate date) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Collection<GtfsRecord> combineForSpecificRoute(LocalDate date, String routeId) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private GtfsRecord createGtfsRecord(Trip currTrip) {
        try {
            Calendar currCalendar = getCalendars().get(currTrip.getServiceId());
            List<StopTime> tmpStopTimes = getStopTimes().get(currTrip.getTripId());
            StopTime currLastStopTime = tmpStopTimes.stream().max(Comparator.comparing(StopTime::getStopSequence)).get();
            Stop currLastStop = getStops().get(currLastStopTime.getStopId());
            StopTime currFirstStopTime = tmpStopTimes.stream().min(Comparator.comparing(StopTime::getStopSequence)).get();
            Stop currFirstStop = getStops().get(currFirstStopTime.getStopId());
            return new GtfsRecord(currTrip, currCalendar, currFirstStopTime, currFirstStop, currLastStopTime, currLastStop);
        } catch (Exception ex) {
            logger.error("unexpected exception in createGtfsRecord", ex);
            logger.error("currTrip: {}", currTrip.toString());
            return null;
        }
    }
}
