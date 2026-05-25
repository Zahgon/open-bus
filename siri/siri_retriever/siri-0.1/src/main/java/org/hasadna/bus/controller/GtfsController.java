package org.hasadna.bus.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.hasadna.bus.entity.gtfs.Route;
import org.hasadna.bus.entity.gtfs.RouteSearchParams;
import org.hasadna.bus.entity.gtfs.Stop;
import org.hasadna.bus.service.SiriConsumeService;
import org.hasadna.bus.service.gtfs.ReadRoutesFile;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@RestController
@Profile("gtfs")
@RequestMapping("/gtfs")
public class GtfsController {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    SiriConsumeService siriConsumeService;

    @Autowired
    ReadRoutesFile rrf;

    // returns details about lineref, including the line published name, and list of stopCodes for all its stops
    @RequestMapping(value = "/line/ref/{lineRef}", method = { RequestMethod.GET }, produces = "application/json")
    public Route retrieveLineRefDetails(@PathVariable String lineRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/line/short/name/{publishedName}", method = { RequestMethod.GET }, produces = "application/json")
    public Map<String, List<Route>> retrieveLineRefDetailsByPublishedName(@PathVariable String publishedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //// use POST with body like this example:
    //    {
    //        "publishedName":"480",
    //            "cityName":"תל אביב"
    //    }
    @RequestMapping(value = "/line/short/name/search", method = { RequestMethod.POST }, produces = "application/json")
    public List<Route> retrieveLineRefDetailsByPublishedName(@RequestBody RouteSearchParams rsp) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // return details about the specified stop (identified by its stopCode)
    @RequestMapping(value = "/stop/details/code/{stopCode}", method = { RequestMethod.GET }, produces = "application/json")
    public Stop retrieveStopDetails(@PathVariable String stopCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    // return details about the specified stop (identified by its stopCode)
    @RequestMapping(value = "/stop/details/id/{stopId}", method = { RequestMethod.GET }, produces = "application/json")
    public Stop retrieveStopDetailsById(@PathVariable String stopId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
