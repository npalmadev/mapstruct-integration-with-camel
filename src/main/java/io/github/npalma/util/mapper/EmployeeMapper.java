package io.github.npalma.util.mapper;

import io.github.npalma.model.Address;
import io.github.npalma.dto.EmployeeDto;
import io.github.npalma.model.Job;
import io.github.npalma.model.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.stream.Collectors;
import java.util.stream.Stream;

@Mapper(componentModel = "jakarta")
public interface EmployeeMapper {

    @Mapping(target = "userId", source = "user.id")
    @Mapping(target = "emailAddress", source = "user.email")
    @Mapping(target = "fullName", expression = "java(getFullName(user.getName(), user.getLastName()))")
    @Mapping(target = "age", source = "user.age")
    @Mapping(target = "date", source = "user.creationDate")
    @Mapping(target = "fullAddress", expression = "java(getFullAddress(user.getAddress()))")
    @Mapping(target = "jobTitle", source = "job.title")
    @Mapping(target = "jobSalary", source = "job.salary")
    EmployeeDto map(User user, Job job);

    default String getFullAddress(Address address) {
        if (address == null) return "";
        return Stream.of(address.getNumber(), address.getStreet(), address.getState(), address.getCity())
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.joining(" "));
    }

    default String getFullName(String name, String lastName) {
        return Stream.of(name, lastName)
                .filter(s -> s != null && !s.isEmpty())
                .collect(Collectors.joining(" "));
    }

}