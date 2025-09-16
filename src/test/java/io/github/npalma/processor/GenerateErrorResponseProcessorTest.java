package io.github.npalma.processor;

import io.github.npalma.dto.ErrorResponseDTO;
import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.impl.DefaultCamelContext;
import org.apache.camel.support.DefaultExchange;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GenerateErrorResponseProcessorTest {

    private Exchange exchange;
    private GenerateErrorResponseProcessor generateErrorResponseProcessor;

    @BeforeEach
    void setUp() {
        CamelContext context = new DefaultCamelContext();
        exchange = new DefaultExchange(context);
        generateErrorResponseProcessor = new GenerateErrorResponseProcessor();
    }

    @Test
    void shouldGenerateErrorResponseFromExceptionAndStatusCode() throws Exception {
        Exception simulatedException = new IllegalArgumentException("Datos inválidos");
        exchange.setProperty(Exchange.EXCEPTION_CAUGHT, simulatedException);
        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 400);

        generateErrorResponseProcessor.process(exchange);

        ErrorResponseDTO result = exchange.getIn().getBody(ErrorResponseDTO.class);
        assertEquals(400, result.getStatus());
        assertEquals("IllegalArgumentException", result.getCause());
        assertEquals("Datos inválidos", result.getMessage());
        assertEquals(400, exchange.getIn().getHeader(Exchange.HTTP_RESPONSE_CODE));
    }

    @Test
    void shouldDefaultTo500WhenStatusIsNull() throws Exception {
        Exception simulatedException = new NullPointerException("Falta información");
        exchange.setProperty(Exchange.EXCEPTION_CAUGHT, simulatedException);

        generateErrorResponseProcessor.process(exchange);

        ErrorResponseDTO result = exchange.getIn().getBody(ErrorResponseDTO.class);
        assertEquals(500, result.getStatus());
        assertEquals("NullPointerException", result.getCause());
        assertEquals("Falta información", result.getMessage());
        assertEquals(500, exchange.getIn().getHeader(Exchange.HTTP_RESPONSE_CODE));
    }

}