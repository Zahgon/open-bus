package org.hasadna.bus.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.*;

@RestController
public class DownloadController {

    @RequestMapping(value = "siri/results", produces = { MediaType.APPLICATION_OCTET_STREAM_VALUE }, method = RequestMethod.GET)
    public void getFile(@RequestParam(value = "fileName", required = false) String fileName, HttpServletRequest request, HttpServletResponse response) throws IOException {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
