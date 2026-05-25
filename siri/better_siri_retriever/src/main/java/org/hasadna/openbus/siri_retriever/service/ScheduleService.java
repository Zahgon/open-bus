package org.hasadna.openbus.siri_retriever.service;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.hasadna.openbus.siri_retriever.entity.Command;
import org.hasadna.openbus.siri_retriever.entity.SchedulingData;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.time.Clock;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class ScheduleService {

    protected final Logger logger = LoggerFactory.getLogger(ScheduleService.class);

    public static Clock DEFAULT_CLOCK = Clock.systemDefaultZone();

    @Value("${scheduler.default.interval.between.executions.minutes:3}")
    private int defaultTimeBetweenExecutionsOfSameCommandInMinutes;

    @Value("${scheduler.enable:true}")
    boolean schedulerEnable;

    @Value("${scheduler.inactive.routes.mechanism.enabled:true}")
    boolean schedulerInactiveMechanismEnabled;

    @Value("${scheduler.data.file:/home/evyatar/logs/schedules/siri.schedule.3.Monday.json.2018-10-29}")
    public String dataFileFullPath;

    public List<Command> readSchedulingDataAllFiles(String location) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public List<Command> readSchedulingData(String dataFile) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    private boolean match(final String name, final String pattern) {
        String prefix = pattern.split("\\*")[0];
        String suffix = pattern.split("\\*")[1];
        return name.startsWith(prefix) && name.endsWith(suffix);
    }

    private List<Command> unifyAllLists(List<List<Command>> all) {
        List<Command> list = new ArrayList<>();
        for (List<Command> each : all) {
            list.addAll(each);
        }
        return list;
    }
}
