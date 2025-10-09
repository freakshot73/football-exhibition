package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.UserDTO;
import com.example.football_exhibition.dto.UserRequest;
import com.example.football_exhibition.entity.User;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", unmappedTargetPolicy = org.mapstruct.ReportingPolicy.IGNORE)
public interface UserMapper {

    UserDTO toDto(User user);

    User toEntity(UserDTO dto);

    User toEntity(UserRequest req);

    UserDTO toDto(UserRequest req);
}
