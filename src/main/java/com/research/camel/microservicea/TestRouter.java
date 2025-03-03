package com.research.camel.microservicea;


import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.stereotype.Component;

@Component
public class TestRouter extends RouteBuilder {
   
	@Override
    public void configure() throws Exception {
        restConfiguration()
            .port(9444) // Ensure this matches your server port
            .bindingMode(RestBindingMode.auto);

        from("rest:get:headers2")
        .to("direct:headersRoute2");

        from("direct:headersRoute2")
            .process(new HeaderLoggingProcessor())
            .setBody(constant("Hello, World!"))
            .to("log:test");
        
        from("rest:get:method")
        .process(new HeaderLoggingProcessor())
        .to("direct:methodtesting");
        
        from("direct:methodtesting")
        .bean(LoggingBean.class, "logMessage");
    }
}

