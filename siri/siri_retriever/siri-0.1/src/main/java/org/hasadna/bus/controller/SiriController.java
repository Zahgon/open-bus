package org.hasadna.bus.controller;

import org.hasadna.bus.entity.GetStopMonitoringServiceResponse;
import org.hasadna.bus.entity.gtfs.Route;
import org.hasadna.bus.service.ScheduleRetrieval;
import org.hasadna.bus.service.SiriConsumeService;
import org.hasadna.bus.service.SiriParseService;
import org.hasadna.bus.service.gtfs.ReadRoutesFile;
import org.hasadna.bus.service.gtfs.ReadRoutesFileImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/data")
public class SiriController {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    SiriConsumeService siriConsumeService;

    @Autowired
    SiriParseService siriParseService;

    @Autowired
    ScheduleRetrieval scheduleRetrieval;

    @Autowired
    ReadRoutesFile rrf;

    @RequestMapping(value = "/soap/oneStop/{stopCode}/{lineRef}/{previewInterval}/{maxStopVisits}", method = { RequestMethod.GET }, produces = "application/xml")
    public GetStopMonitoringServiceResponse retrieveSiriDataOneStopAndLineRefAndPreviewIntervalSoap(@PathVariable String stopCode, @PathVariable String lineRef, @PathVariable String previewInterval, @PathVariable int maxStopVisits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/schedule/all", method = { RequestMethod.GET }, produces = "application/json")
    public Object[] findAllSchedulingForRetrieval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/schedule/active", method = { RequestMethod.GET }, produces = "application/json")
    public Object[] findActiveSchedulingForRetrieval() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/schedule/{stopCode}/{lineRef}", method = { RequestMethod.GET }, produces = "application/xml")
    public String addSchedulingForRetrieval(@PathVariable String stopCode, @PathVariable String lineRef, @RequestParam(defaultValue = "PT2H") String previewInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/schedule/remove/{lineRef}", method = { RequestMethod.GET }, produces = "application/xml")
    public String removeSchedulingByLineRef(@PathVariable String lineRef) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/current/{linePublishedName}", method = { RequestMethod.GET }, produces = "application/json")
    public List<Route> retrieveCurrentSiriDataForLineByPublishedName(@PathVariable String linePublishedName) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    //    @RequestMapping(value="/sample/{dummy}", method={RequestMethod.GET}, produces = "application/xml")
    //    public String retrieveSiriData(@PathVariable String dummy) {
    //        logger.info("before requesting Siri: {}", dummy);
    //        String result = siriConsumeService.retrieveFromSiri(dummy);
    //        logger.info("after requesting Siri: {}", dummy);
    //        logger.info(result);
    //        return result;
    //    }
    @RequestMapping(value = "/oneStop/{stopCode}", method = { RequestMethod.GET }, produces = "application/xml")
    public String retrieveSiriDataOneStop(@PathVariable String stopCode) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/oneStop/{stopCode}/{previewInterval}", method = { RequestMethod.GET }, produces = "application/xml")
    public String retrieveSiriDataOneStopAndPreviewInterval(@PathVariable String stopCode, @PathVariable String previewInterval) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @RequestMapping(value = "/oneStop/{stopCode}/{lineRef}/{previewInterval}/{maxStopVisits}", method = { RequestMethod.GET }, produces = "application/xml")
    public String retrieveSiriDataOneStopAndLineRefAndPreviewInterval(@PathVariable String stopCode, @PathVariable String lineRef, @PathVariable String previewInterval, @PathVariable int maxStopVisits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * passes the xml as is to Siri
     * The only replacement is of __TIMESTAMP__
     * @param xmlBody
     * @return
     */
    @RequestMapping(value = "/post", method = RequestMethod.POST)
    public String post(@RequestBody String xmlBody) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @GetMapping(value = "/schedules/read/all")
    public String reReadAllSchedules() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
