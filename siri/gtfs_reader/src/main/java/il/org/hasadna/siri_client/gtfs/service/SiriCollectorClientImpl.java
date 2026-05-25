package il.org.hasadna.siri_client.gtfs.service;

import il.org.hasadna.siri_client.gtfs.main.GtfsCollectorConfiguration;
import java.net.HttpURLConnection;
import java.net.URL;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class SiriCollectorClientImpl implements SiriCollectorClient {

    private static Logger logger = LoggerFactory.getLogger(SiriCollectorClientImpl.class);

    @Override
    public int reschedule() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
