package io.github.npalma.dto;

import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.*;

@Setter
@Getter
@ToString
@NoArgsConstructor
@AllArgsConstructor
@RegisterForReflection
public class ErrorResponseDTO {

    private Integer status;
    private String cause;
    private String message;

}