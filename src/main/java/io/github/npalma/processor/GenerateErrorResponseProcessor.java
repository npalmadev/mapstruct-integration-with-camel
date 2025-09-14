package io.github.npalma.processor;

import io.github.npalma.dto.ErrorResponseDTO;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

@ApplicationScoped
public class GenerateErrorResponseProcessor implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {
        Exception exception = exchange.getProperty(Exchange.EXCEPTION_CAUGHT, Exception.class);
        Integer status = exchange.getIn().getHeader(Exchange.HTTP_RESPONSE_CODE, Integer.class);
        ErrorResponseDTO errorResponse = new ErrorResponseDTO();
        errorResponse.setStatus(status == null ? 500 : status);
        errorResponse.setCause(exception.getClass().getSimpleName());
        errorResponse.setMessage(exception.getMessage());
        exchange.getIn().setBody(errorResponse);
        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, errorResponse.getStatus());
    }

}