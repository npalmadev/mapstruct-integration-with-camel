package io.github.npalma.model;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@RegisterForReflection
public class User {

    private Long id;
    private String email;
    private String name;
    private String lastName;
    private Integer age;
    private String creationDate;
    private Address address;

}