package com.research.camel.microservicea;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
class LoggingBean {
    private static final Logger logger = LoggerFactory.getLogger(LoggingBean.class);

    public void logMessage(String body, Map<String, Object> headers) {
        logger.info("Received message: {}", body);
        logger.info("Headers: {}", headers);
    }
    
    public void flag(String body, Map<String, Object> headers) {
    	logger.info("Flag method running");
    	logger.info("Received message: {}", body);
        logger.info("Headers: {}", headers);
    }
    
    public void logExchange(org.apache.camel.Exchange exchange) {
    	String body = exchange.getIn().getBody(String.class);
        Map<String, Object> headers = exchange.getIn().getHeaders();
        logger.info("Received message: {}", body);
        logger.info("Headers: {}", headers);
        
    }
}

@Component
class RestCamelRoute extends RouteBuilder {
    @Override
    public void configure() throws Exception {
        restConfiguration()
            .component("servlet")
            .contextPath("/services")
            .bindingMode(RestBindingMode.auto);

        rest("/methodtest")
            .post()
            .to("direct:logMessage");

        from("direct:logMessage")
            .bean(LoggingBean.class, "logMessage");
    }
}
