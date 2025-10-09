package com.example.football_exhibition.mapper;

import com.example.football_exhibition.dto.UserDTO;
import com.example.football_exhibition.dto.UserRequest;
import com.example.football_exhibition.entity.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-10-09T11:57:03+0530",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.12 (Oracle Corporation)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public UserDTO toDto(User user) {
        if ( user == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        userDTO.setId( user.getId() );
        userDTO.setUsername( user.getUsername() );
        userDTO.setRole( user.getRole() );
        userDTO.setAccountNonLocked( user.isAccountNonLocked() );
        userDTO.setEnabled( user.isEnabled() );
        userDTO.setAdmin( user.isAdmin() );
        userDTO.setUser( user.isUser() );
        userDTO.setFailedAttempts( user.getFailedAttempts() );
        userDTO.setEmail( user.getEmail() );
        userDTO.setEmailVerified( user.isEmailVerified() );
        userDTO.setFirstName( user.getFirstName() );
        userDTO.setLastName( user.getLastName() );
        userDTO.setFullName( user.getFullName() );
        userDTO.setLastLoginDate( user.getLastLoginDate() );
        userDTO.setCreatedDate( user.getCreatedDate() );
        userDTO.setLastModifiedDate( user.getLastModifiedDate() );
        userDTO.setLastLoginIp( user.getLastLoginIp() );
        userDTO.setCreatedBy( user.getCreatedBy() );
        userDTO.setLastModifiedBy( user.getLastModifiedBy() );

        return userDTO;
    }

    @Override
    public User toEntity(UserDTO dto) {
        if ( dto == null ) {
            return null;
        }

        User user = new User();

        user.setId( dto.getId() );
        user.setCreatedDate( dto.getCreatedDate() );
        user.setLastModifiedDate( dto.getLastModifiedDate() );
        user.setCreatedBy( dto.getCreatedBy() );
        user.setLastModifiedBy( dto.getLastModifiedBy() );
        user.setUsername( dto.getUsername() );
        user.setRole( dto.getRole() );
        user.setAccountNonLocked( dto.isAccountNonLocked() );
        user.setEnabled( dto.isEnabled() );
        user.setFailedAttempts( dto.getFailedAttempts() );
        user.setLastLoginDate( dto.getLastLoginDate() );
        user.setLastLoginIp( dto.getLastLoginIp() );
        user.setEmail( dto.getEmail() );
        user.setEmailVerified( dto.isEmailVerified() );
        user.setFirstName( dto.getFirstName() );
        user.setLastName( dto.getLastName() );

        return user;
    }

    @Override
    public User toEntity(UserRequest req) {
        if ( req == null ) {
            return null;
        }

        User user = new User();

        user.setUsername( req.getUsername() );
        user.setPassword( req.getPassword() );
        user.setRole( req.getRole() );
        user.setEnabled( req.isEnabled() );
        user.setEmail( req.getEmail() );
        user.setFirstName( req.getFirstName() );
        user.setLastName( req.getLastName() );

        return user;
    }

    @Override
    public UserDTO toDto(UserRequest req) {
        if ( req == null ) {
            return null;
        }

        UserDTO userDTO = new UserDTO();

        userDTO.setUsername( req.getUsername() );
        userDTO.setRole( req.getRole() );
        userDTO.setEnabled( req.isEnabled() );
        userDTO.setEmail( req.getEmail() );
        userDTO.setFirstName( req.getFirstName() );
        userDTO.setLastName( req.getLastName() );

        return userDTO;
    }
}
