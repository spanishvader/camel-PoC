package com.research.camel.microservicea;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HeaderLoggingProcessor implements Processor {

    private static final Logger LOG = LoggerFactory.getLogger(HeaderLoggingProcessor.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        var headers = exchange.getIn().getHeaders();

        for (var entry : headers.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            LOG.info("Header [{}]: {}", key, value);
        }
    }
}
