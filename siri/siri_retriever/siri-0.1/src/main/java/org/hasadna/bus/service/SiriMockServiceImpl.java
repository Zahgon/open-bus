package org.hasadna.bus.service;

import io.micrometer.core.annotation.Timed;
import io.micrometer.core.instrument.*;
import io.micrometer.datadog.DatadogConfig;
import io.micrometer.datadog.DatadogMeterRegistry;
import org.hasadna.bus.entity.GetStopMonitoringServiceResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.annotation.Profile;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
import uk.org.siri.siri.LineRefStructure;
import uk.org.siri.siri.MonitoredVehicleJourneyStructure;
import uk.org.siri.siri.NaturalLanguageStringStructure;
import static org.hasadna.bus.util.DateTimeUtils.DEFAULT_CLOCK;
import javax.annotation.PostConstruct;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBElement;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Unmarshaller;
import javax.xml.soap.MessageFactory;
import javax.xml.soap.SOAPException;
import javax.xml.soap.SOAPMessage;
import javax.xml.transform.stream.StreamSource;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.StringReader;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Clock;
import java.time.Duration;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import java.util.concurrent.TimeUnit;

@Component
@Profile("test")
public class SiriMockServiceImpl implements SiriConsumeService {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    final String SIRI_SERVICES_URL = "http://siri.motrealtime.co.il:8081/Siri/SiriServices";

    //    @Autowired
    //    private DatadogMeterRegistry registry;
    @Autowired
    ReadFile readFile;

    @Override
    public GetStopMonitoringServiceResponse retrieveSiri(Command command) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private void invokeAccordingTo(Command command) {
        // currently we have only one "extended" implementation, so it is here
        try {
            int sleepTimeInMs = command.maxStopVisits * 1000;
            logger.info("start executing {}: sleep {} ms", command.description, sleepTimeInMs);
            Thread.sleep(sleepTimeInMs);
            logger.info("end sleep {} ms", sleepTimeInMs);
        } catch (InterruptedException e) {
            // absorb on purpose
        }
    }

    @Override
    public String retrieveFromSiri(String request) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String retrieveOneStop(String stopCode, String previewInterval, int maxStopVisits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    Random r = new Random();

    @Override
    public String retrieveSpecificLineAndStop(String stopCode, String previewInterval, String lineRef, int maxStopVisits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String readFromFile(String name) {
        return readFile.readFromFile(name);
    }

    private ThreadLocal<Unmarshaller> jaxbUnmarshaller = new ThreadLocal<>();

    public GetStopMonitoringServiceResponse retrieveSiri(String stopCode, String previewInterval, String lineRef, int maxStopVisits) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private HttpHeaders createHeaders() {
        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "text/xml; charset=utf-8");
        return headers;
    }

    private String generateTimestamp() {
        return LocalDateTime.now(DEFAULT_CLOCK).format(DateTimeFormatter.ISO_DATE_TIME);
    }

    private String generateTimestamp(LocalDateTime ldt) {
        return ldt.format(DateTimeFormatter.ISO_DATE_TIME);
    }
}
