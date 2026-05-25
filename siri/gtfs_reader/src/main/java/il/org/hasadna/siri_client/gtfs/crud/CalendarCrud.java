package il.org.hasadna.siri_client.gtfs.crud;

import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.stream.Stream;

/**
 * @author Aviv Sela
 */
public class CalendarCrud extends AbstractFileCrud<Calendar> {

    public CalendarCrud(Path file) throws IOException {
        super(file);
    }

    @Override
    Calendar parseLine(String string) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Stream<Calendar> getRelevantCalendarItems(LocalDate currentDate) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
