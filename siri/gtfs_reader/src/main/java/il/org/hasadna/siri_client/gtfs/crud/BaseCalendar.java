package il.org.hasadna.siri_client.gtfs.crud;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.EnumSet;
import java.util.Iterator;
import java.util.List;

/**
 * @author Aviv Sela
 */
public class BaseCalendar implements Calendar {

    private ServiceId serviceId;

    private EnumSet<DayOfWeek> validDays;

    private LocalDate startDate;

    private LocalDate endDate;

    static DateTimeFormatter dateFormat = DateTimeFormatter.ofPattern("yyyyMMdd");

    public static BaseCalendar parse(String csvRow) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public BaseCalendar(ServiceId serviceId, EnumSet<DayOfWeek> validDays, LocalDate startDate, LocalDate endDate) {
        this.serviceId = serviceId;
        this.validDays = validDays;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    @Override
    public ServiceId getServiceId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public EnumSet<DayOfWeek> getValidDays() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public boolean isDayValid(DayOfWeek day) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate getStartDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public LocalDate getEndDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
