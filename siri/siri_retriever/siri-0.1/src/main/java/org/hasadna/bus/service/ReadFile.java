package org.hasadna.bus.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Component;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

@Component
public class ReadFile {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Cacheable("files")
    public String readFromFile(String name) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
