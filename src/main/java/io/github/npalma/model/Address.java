package io.github.npalma.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@RegisterForReflection
public class Address {

    private String number;
    private String street;
    private String state;
    private String city;

}