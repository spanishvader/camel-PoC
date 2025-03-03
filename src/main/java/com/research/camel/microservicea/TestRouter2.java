package com.research.camel.microservicea;


import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.rest.RestBindingMode;
import org.springframework.stereotype.Component;

@Component
public class TestRouter2 extends RouteBuilder {
   
	@Override
    public void configure() throws Exception {
        restConfiguration()
            .component("servlet")
            .contextPath("/services")
            .port(9443) // Ensure this matches your server port
            .bindingMode(RestBindingMode.auto);

        from("servlet:headers?httpMethod=GET")
        .routeId("headersRoute")
        .to("direct:headersRoute");

        from("direct:headersRoute")
            .process(new HeaderLoggingProcessor())
            .setBody(constant("Hello, World!"))
            .to("log:test");
    }
}

