package io.github.npalma.processor;

import io.github.npalma.dto.EmployeeDto;
import io.github.npalma.dto.JobUserDto;
import io.github.npalma.util.mapper.EmployeeMapper;
import jakarta.enterprise.context.ApplicationScoped;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;

@ApplicationScoped
public class MapEmployeeProcessor implements Processor {

    private final EmployeeMapper employeeMapper;

    public MapEmployeeProcessor(EmployeeMapper employeeMapper) {
        this.employeeMapper = employeeMapper;
    }

    @Override
    public void process(Exchange exchange) throws Exception {
        JobUserDto dto = exchange.getMessage().getBody(JobUserDto.class);
        EmployeeDto employeeDto = employeeMapper.map(dto.getUser(), dto.getJob());
        exchange.getMessage().setBody(employeeDto);
    }

}