package io.github.npalma.route;

import io.github.npalma.dto.EmployeeDto;
import io.github.npalma.dto.JobUserDto;
import io.github.npalma.processor.GenerateErrorResponseProcessor;
import io.github.npalma.processor.MapEmployeeProcessor;
import io.github.npalma.util.mapper.EmployeeMapper;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.core.MediaType;
import lombok.RequiredArgsConstructor;
import org.apache.camel.Exchange;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.model.dataformat.JsonLibrary;
import org.apache.camel.model.rest.RestBindingMode;

@ApplicationScoped
@RequiredArgsConstructor
public class EmployeeRoute extends RouteBuilder {

    private final GenerateErrorResponseProcessor generateErrorResponseProcessor;

    private final MapEmployeeProcessor mapEmployeeProcessor;

    private final EmployeeMapper employeeMapper;

    @Override
    public void configure() throws Exception {

        onException(Exception.class)
                .handled(true)
                .to("direct:internalServerError")
                .setHeader(Exchange.CONTENT_TYPE, constant(MediaType.APPLICATION_JSON));

        restConfiguration()
                .bindingMode("off")
                .enableCORS(true)
                .contextPath("/api")
                .dataFormatProperty("prettyPrint", "true");

        rest("/employee")
                .description("Servicio para sincronizar la creación de empleados con la oficina central")
                .bindingMode(RestBindingMode.off)
                .consumes("application/json")
                .produces("application/json")

                .post("/add/one")
                .description("Agrega un nuevo empleado a partir de datos laborales y de usuario")
                .type(JobUserDto.class)
                .outType(EmployeeDto.class)
                .to("direct:addEmployeeOne")

                .post("/add/two")
                .description("Agrega un nuevo empleado a partir de datos laborales y de usuario")
                .type(JobUserDto.class)
                .outType(EmployeeDto.class)
                .to("direct:addEmployeeTwo");

        from("direct:addEmployeeOne")
                .routeId("add-employee-route-one")
                .to("log:addEmployee?level=INFO&showAll=true")
                .unmarshal().json(JsonLibrary.Jackson, JobUserDto.class)
                .choice()
                    .when(simple("${body} == null || ${body.user} == null || ${body.job} == null"))
                        .log("Petición fallida: el DTO de entrada o sus campos 'user'/'job' son nulos.")
                        .throwException(new IllegalArgumentException("El DTO de entrada o sus campos 'user' o 'job' no pueden ser nulos."))
                    .otherwise()
                        .log("Petición válida: procesando el mapeo del empleado.")
                        .bean(employeeMapper, "map(${body.user}, ${body.job})")
                        .to("log:mappedEmployee?level=INFO&showAll=true")
                .end()
                .marshal().json(JsonLibrary.Jackson);

        from("direct:addEmployeeTwo")
                .routeId("add-employee-route-two")
                .to("log:addEmployee?level=INFO&showAll=true").id("logAddEmployee")
                .unmarshal().json(JsonLibrary.Jackson, JobUserDto.class)
                .choice()
                    .when(simple("${body} == null || ${body.user} == null || ${body.job} == null"))
                        .log("Petición fallida: el DTO de entrada o sus campos 'user'/'job' son nulos.")
                        .throwException(new IllegalArgumentException("El DTO de entrada o sus campos 'user' o 'job' no pueden ser nulos."))
                    .otherwise()
                        .log("Petición válida: procesando el mapeo del empleado.")
                        .process(mapEmployeeProcessor)
                        .to("log:mappedEmployee?level=INFO&showAll=true").id("logMappedEmployee")
                .end()
                .marshal().json(JsonLibrary.Jackson)
                .log("AddEmployeeTwo final response: ${body}");

        from("direct:internalServerError")
                .routeId("errorInternal")
                .process(generateErrorResponseProcessor)
                .setHeader(Exchange.CONTENT_TYPE, constant(MediaType.APPLICATION_JSON))
                .marshal().json(JsonLibrary.Jackson)
                .log("InternalServerError final response: ${body}");;

    }

}