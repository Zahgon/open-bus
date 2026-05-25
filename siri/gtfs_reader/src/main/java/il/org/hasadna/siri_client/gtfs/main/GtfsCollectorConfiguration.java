package il.org.hasadna.siri_client.gtfs.main;

import static il.org.hasadna.siri_client.gtfs.crud.GtfsRetriever.GTFS_FILE_PREFIX;
import static il.org.hasadna.siri_client.gtfs.crud.GtfsRetriever.UNZIPPED_MAKAT_FILE_PREFIX;
import static il.org.hasadna.siri_client.gtfs.crud.GtfsRetriever.ZIPPED_MAKAT_FILE_PREFIX;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class GtfsCollectorConfiguration {

    private static final int DEFAULT_BACKUP_FILES_STORE_TIME_IN_DAYS = 5;

    private final LocalTime DEFAULT_WHEN_TO_DOWNLOAD = LocalTime.of(3, 30);

    private final LocalDate DEFAULT_DATE_OF_LAST_DOWNLOAD = LocalDate.of(2000, 1, 1);

    private final long DEFAULT_SECONDS_BETWEEN_CHECKS_IN_MILLISECONDS = TimeUnit.MINUTES.toMillis(15);

    private final String DEFAULT_RESCHEDULE_URL = "http://localhost:8080/data/schedules/read/all";

    private final List<String> DEFAULT_LIST_OF_AGENCIES = Collections.singletonList("5");

    private final List<String> DEFAULT_LIST_OF_BACKUP_FILE_PREFIXES = Arrays.asList(GTFS_FILE_PREFIX, ZIPPED_MAKAT_FILE_PREFIX, UNZIPPED_MAKAT_FILE_PREFIX);

    private static Boolean downloadTodaysFile = true;

    private static Boolean gtfsDownloadDisabled = false;

    private static LocalTime whenToDownload;

    private static LocalDate dateOfLastDownload;

    private static long millisecondsBetweenGtfsChecks;

    private static String schedulesLocation;

    private static String rescheduleUrl;

    private static List<String> agencies;

    private static List<String> backupFilesPrefixes;

    private static String gtfsRawFilesBackupDirectory;

    private static long gtfsConnectTimeoutMilliseconds = 10000;

    private static int gtfsBackupFilesStoreTimeInDays = 5;

    public static long getGtfsConnectTimeoutMilliseconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.connect.timeout.milliseconds:10000}")
    public void setGtfsConnectTimeoutMilliseconds(long gtfsConnectTimeoutMilliseconds) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getGtfsRawFilesBackupDirectory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.RawFilesBackupDirectory:/tmp/}")
    public void setGtfsRawFilesBackupDirectory(String gtfsRawFilesBackupDirectory) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.gtfsDownloadDisabled:false}")
    public void setDisableDownload(Boolean disableDownload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Boolean getGtfsDownloadDisabled() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getDownloadTodaysFile() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.downloadToday:true}")
    public void setDownloadTodaysFile(Boolean downloadTodaysFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalTime getWhenToDownload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.whenToDownload:}")
    public void setWhenToDownload(String whenToDownload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static LocalDate getDateOfLastDownload() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.dateOfLastDownload:}")
    public void setDateOfLastDownload(String dateOfLastDownload) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static long getMillisecondsBetweenGtfsChecks() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.millisecondsBetweenGtfsChecks:900000}")
    public void setSecondsBetweenChecks(String secondsBetweenChecks) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getSchedulesLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.schedules.location:/tmp/gtfs}")
    public void setSchedulesLocation(String schedulesLocation) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static String getRescheduleUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.reschedule.url:}")
    public void setRescheduleUrl(String rescheduleUrl) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> getAgencies() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.agencies:}")
    public void setAgencies(String agencies) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.backup.files.prefixes:}")
    public void setBackupFilesPrefixes(String prefixes) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static int getGtfsBackupFilesStoreTimeInDays() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Value("${gtfs.backup.files.store.time.in.days:}")
    public void setGtfsBackupFilesStoreTimeInDays(String gtfsBackupFilesStoreDays) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static List<String> getBackupFilesPrefixes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private List<String> parseList(String s) {
        s = s.substring(1 + s.indexOf("["), s.lastIndexOf("]"));
        String[] items = s.split(",");
        return new ArrayList<>(Arrays.asList(items));
    }
}
