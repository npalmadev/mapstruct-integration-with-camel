package io.github.npalma.processor;

import io.github.npalma.dto.EmployeeDto;
import io.github.npalma.dto.JobUserDto;
import io.github.npalma.model.Address;
import io.github.npalma.model.Job;
import io.github.npalma.model.User;
import io.github.npalma.util.mapper.EmployeeMapper;
import org.apache.camel.CamelContext;
import org.apache.camel.Exchange;
import org.apache.camel.impl.DefaultCamelContext;
import org.apache.camel.support.DefaultExchange;
import org.apache.camel.support.DefaultMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class MapEmployeeProcessorTest {

    private Exchange exchange;
    private MapEmployeeProcessor mapEmployeeProcessor;

    @BeforeEach
    void setUp() {
        CamelContext context = new DefaultCamelContext();
        exchange = new DefaultExchange(context);
        EmployeeMapper employeeMapper = Mappers.getMapper(EmployeeMapper.class);
        mapEmployeeProcessor = new MapEmployeeProcessor(employeeMapper);
    }

    @ParameterizedTest
    @MethodSource("provideExceptionScenarios")
    void testProcessInvalidData(Job job, User user, boolean employeeIsNull, String expectedMessage) throws Exception {
        CamelContext context = new DefaultCamelContext();
        exchange = new DefaultExchange(context);
        exchange.setIn(new DefaultMessage(context));

        JobUserDto inputDto = new JobUserDto(job, user);
        exchange.getIn().setBody(inputDto);

        mapEmployeeProcessor.process(exchange);

        EmployeeDto result = exchange.getMessage().getBody(EmployeeDto.class);
        assertEquals(employeeIsNull, result==null);

        if (result != null && expectedMessage != null) {
            assertEquals(expectedMessage, result.getFullName());
        }
    }

    static Stream<Arguments> provideExceptionScenarios() {
        return Stream.of(
                Arguments.of(createJob(), createUser(createAddress(), "Ana", "González Llanes"), false, "Ana González Llanes"),
                Arguments.of(null, null, true, null),
                Arguments.of(createJob(), createUser(null, null, ""), false, ""),
                Arguments.of(null, createUser(createAddress(), "", null), false, ""),
                Arguments.of(createJob(), null, false, null)
        );
    }

    private static Job createJob() {
        Job job = new Job();
        job.setId(1L);
        job.setTitle("Arquitecta de Software");
        job.setSalary(new BigDecimal("85000.00"));
        return job;
    }

    private static Address createAddress() {
        Address address = new Address();
        address.setNumber("");
        address.setStreet("Calle 23");
        address.setState(null);
        address.setCity("Pinar del Río");
        return address;
    }

    private static User createUser(Address address, String name, String lastName){
        User user = new User();
        user.setId(101L);
        user.setEmail("anagll@example.com");
        user.setName(name);
        user.setLastName(lastName);
        user.setAge(34);
        user.setCreationDate("2023-05-10");
        user.setAddress(address);
        return user;
    }

}