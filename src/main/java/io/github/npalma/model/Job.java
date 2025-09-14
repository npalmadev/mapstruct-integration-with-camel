package io.github.npalma.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.*;

import java.math.BigDecimal;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@RegisterForReflection
public class Job {

    private Long id;
    private String title;
    private BigDecimal salary;

}