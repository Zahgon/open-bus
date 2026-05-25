package il.org.hasadna.siri_client.gtfs.main;

import il.org.hasadna.siri_client.gtfs.analysis.GtfsDataManipulations;
import il.org.hasadna.siri_client.gtfs.analysis.GtfsRecord;
import il.org.hasadna.siri_client.gtfs.analysis.SchedulingDataCreator;
import il.org.hasadna.siri_client.gtfs.crud.DownloadFailedException;
import il.org.hasadna.siri_client.gtfs.crud.GtfsCrud;
import il.org.hasadna.siri_client.gtfs.crud.GtfsRetriever;
import il.org.hasadna.siri_client.gtfs.crud.GtfsZipFile;
import il.org.hasadna.siri_client.gtfs.service.BackupCleanupService;
import il.org.hasadna.siri_client.gtfs.service.SiriCollectorClient;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Collection;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@Service
@EnableScheduling
public class GtfsCollectorService {

    private SiriCollectorClient siriCollectorClient;

    private GtfsRetriever gtfsRetriever;

    private BackupCleanupService backupCleanupService;

    private static LocalDate dateOfLastReschedule = LocalDate.of(2000, 1, 1);

    private LocalDate dateOfLastDownload;

    @Autowired
    public GtfsCollectorService(SiriCollectorClient siriCollectorClient, GtfsRetriever gtfsRetriever, BackupCleanupService backupCleanupService) {
        this.siriCollectorClient = siriCollectorClient;
        this.gtfsRetriever = gtfsRetriever;
        this.backupCleanupService = backupCleanupService;
    }

    private static Logger logger = LoggerFactory.getLogger(GtfsCollectorService.class);

    public void run() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void run(boolean download) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Scheduled(fixedDelayString = "${gtfs.millisecondsBetweenGtfsChecks:900000}")
    public void scheduleGtfs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
