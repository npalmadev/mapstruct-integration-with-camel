package io.github.npalma.dto;

import io.github.npalma.model.Job;
import io.github.npalma.model.User;
import io.quarkus.runtime.annotations.RegisterForReflection;
import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@RegisterForReflection
public class JobUserDto {

    private Job job;
    private User user;

}