package com.example.football_exhibition.security;

import com.example.football_exhibition.entity.User;
import com.example.football_exhibition.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final UserService userService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userService.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));

        return new CustomUserPrincipal(user);
    }

    public static class CustomUserPrincipal extends User implements UserDetails {

        public CustomUserPrincipal(User user) {
            super();
            setId(user.getId());
            setUsername(user.getUsername());
            setPassword(user.getPassword());
            setRole(user.getRole());
            setAccountNonLocked(user.isAccountNonLocked());
            setEnabled(user.isEnabled());
            setFailedAttempts(user.getFailedAttempts());
            setLockTime(user.getLockTime());
            setEmail(user.getEmail());
            setEmailVerified(user.isEmailVerified());
            setFirstName(user.getFirstName());
            setLastName(user.getLastName());
            setLastLoginDate(user.getLastLoginDate());
            setLastLoginIp(user.getLastLoginIp());
            setCreatedDate(user.getCreatedDate());
            setLastModifiedDate(user.getLastModifiedDate());
            setCreatedBy(user.getCreatedBy());
            setLastModifiedBy(user.getLastModifiedBy());
        }

        @Override
        public Collection<? extends GrantedAuthority> getAuthorities() {
            return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + getRole()));
        }

        @Override
        public boolean isAccountNonExpired() {
            return true;
        }

        @Override
        public boolean isCredentialsNonExpired() {
            return true;
        }
    }
}
