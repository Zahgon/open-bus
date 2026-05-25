package il.org.hasadna.siri_client.gtfs.crud;

import il.org.hasadna.siri_client.gtfs.main.GtfsCollectorConfiguration;
import java.io.File;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GtfsRetriever {

    private static final String GTFS_FTP_SERVER_HOST = "gtfs.mot.gov.il";

    private static final String GTFS_ZIP_FILE_NAME_ON_FTP = "israel-public-transportation.zip";

    private static final String MAKAT_FILE_NAME_ON_FTP = "TripIdToDate.zip";

    private static final String MAKAT_FILE_NAME_INSIDE_ZIP = "TripIdToDate.txt";

    public static final String ZIPPED_MAKAT_FILE_PREFIX = "makat";

    public static final String UNZIPPED_MAKAT_FILE_PREFIX = "TripIdToDate";

    public static final String GTFS_FILE_PREFIX = "gtfs";

    private static Logger logger = LoggerFactory.getLogger(GtfsRetriever.class);

    private FtpClientService ftpClientService;

    @Autowired
    public GtfsRetriever(FtpClientService ftpClientService) {
        this.ftpClientService = ftpClientService;
    }

    public Path retrieverGtfsFile() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Path findOlderGtfsFile() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Path retrieveMakatFile() throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private String generateFileNameWithDate(String filePrefix, String fileSuffix) {
        return GtfsCollectorConfiguration.getGtfsRawFilesBackupDirectory() + filePrefix + LocalDate.now().toString() + fileSuffix;
    }
}
