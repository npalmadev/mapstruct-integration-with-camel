package io.github.npalma.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@RegisterForReflection
public class EmployeeDto {

    private Long userId;
    private String emailAddress;
    private String fullName;
    private Integer age;
    private String date;
    private String fullAddress;
    private String jobTitle;
    private BigDecimal jobSalary;

}