package org.hasadna.bus.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Recover;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Component;
import org.springframework.util.StopWatch;
import org.springframework.web.client.*;

@Component
public class HttpPostRestTemplateImpl implements HttpPost {

    protected final Logger logger = LoggerFactory.getLogger(this.getClass());

    @Autowired
    RestTemplateBuilder restTemplateBuilder;

    /**
     * This implementation of post http request uses the Spring Retry functionality.
     * This configuration or retryable
     * value = { HttpServerErrorException.class }, maxAttempts = 5, backoff = @Backoff(delay = 1000, multiplier = 2)
     * will execute 5 attempts (if needed), with initial delay of 1 second. The delay will be
     * multiplied by 2 for each sunsequent attempt (Exponential Backoff).
     * An attempt will be considered as failed if HttpServerErrorException is thrown by the method.
     * We have seen Siri returning HttpServerErrorException: 503 Service Unavailable
     * on several occasions.
     * If after 5 attempts there is still no proper answer from Siri, the method will return null.
     *
     * @param url
     * @param entity
     * @return
     */
    @Override
    @Retryable(value = { HttpClientErrorException.class, HttpServerErrorException.class }, maxAttempts = 5, backoff = @Backoff(delay = 1000, multiplier = 2))
    public ResponseEntity<String> postHttpRequest(String url, HttpEntity<String> entity) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * this method takes care that after the last attempt,
     * if still no proper answer, the method will return null
     * @param ex
     * @return  null (called only after X attempts as configured above)
     */
    @Recover
    public Double recover(HttpServerErrorException ex) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
