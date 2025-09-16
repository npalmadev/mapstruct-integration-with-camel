package io.github.npalma.route;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.AdviceWith;
import org.apache.camel.component.mock.MockEndpoint;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@QuarkusTest
class EmployeeRouteTest {

    @Inject
    ProducerTemplate producerTemplate;

    @Inject
    CamelContext camelContext;

    @AfterEach
    void tearDown() throws Exception {
        MockEndpoint.resetMocks(camelContext);
        camelContext.getRouteController().stopRoute("add-employee-route-one");
        camelContext.getRouteController().stopRoute("add-employee-route-two");
    }


    @Test
    void testAddEmployeeOneRoute() throws Exception {
        producerTemplate.start();

        AdviceWith.adviceWith(camelContext, "add-employee-route-one", routeBuilder -> {
            routeBuilder.replaceFromWith("direct:start");
        });

        String body = getJobUserDto();
        Exchange exchange = producerTemplate.send("direct:start", ex -> {
            ex.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
            ex.getIn().setBody(body);
        });

        String result = exchange.getMessage().getBody(String.class);
        assertNotNull(result);
        assertTrue(result.contains("Pedro Rodríguez Pérez"));

        producerTemplate.stop();
    }

    @Test
    void testAddEmployeeOneRouteWithNullBodyTriggersError() throws Exception {
        producerTemplate.start();

        AdviceWith.adviceWith(camelContext, "add-employee-route-one", routeBuilder -> {
            routeBuilder.replaceFromWith("direct:start");
        });

        String body = """
                {
                    "job": null,
                    "user": null
                }
                 """;
        Exchange exchange = producerTemplate.send("direct:start", ex -> {
            ex.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
            ex.getIn().setBody(body);
        });

        String result = exchange.getMessage().getBody(String.class);
        assertNotNull(result);
        assertTrue(result.contains("El DTO de entrada o sus campos 'user' o 'job' no pueden ser nulos."));

        producerTemplate.stop();
    }

    @Test
    void testAddEmployeeTwoRoute() throws Exception {
        producerTemplate.start();

        AdviceWith.adviceWith(camelContext, "add-employee-route-two", routeBuilder -> {
            routeBuilder.replaceFromWith("direct:start");
        });

        String body = getJobUserDto();
        Exchange exchange = producerTemplate.send("direct:start", ex -> {
            ex.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
            ex.getIn().setBody(body);
        });

        String result = exchange.getMessage().getBody(String.class);
        assertNotNull(result);
        assertTrue(result.contains("Pedro Rodríguez Pérez"));

        producerTemplate.stop();
    }

    @Test
    void testAddEmployeeTwoRouteWithNullBodyTriggersError() throws Exception {
        producerTemplate.start();

        AdviceWith.adviceWith(camelContext, "add-employee-route-two", routeBuilder -> {
            routeBuilder.replaceFromWith("direct:start");
        });

        String body = """
                {
                    "job": null,
                    "user": null
                }
                 """;
        Exchange exchange = producerTemplate.send("direct:start", ex -> {
            ex.getIn().setHeader(Exchange.CONTENT_TYPE, "application/json");
            ex.getIn().setBody(body);
        });

        String result = exchange.getMessage().getBody(String.class);
        assertNotNull(result);
        assertTrue(result.contains("El DTO de entrada o sus campos 'user' o 'job' no pueden ser nulos."));

        producerTemplate.stop();
    }

    private static String getJobUserDto() {
        return """
                {
                    "job": {
                        "title": "Senior Developer",
                        "salary": 85000
                    },
                    "user": {
                        "id": 123,
                        "email": "pedro.rodriguez@example.com",
                        "name": "Pedro",
                        "lastName": "Rodríguez Pérez",
                        "age": 34,
                        "creationDate": "2023-04-06T10:30:00",
                        "address": {
                            "number": "42",
                            "street": "Calle Martí",
                            "state": "Pinar del Río",
                            "city": "Pinar del Río"
                        }
                    }
                 }""";
    }

}