package com.example.football_exhibition.service.impl;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.dto.UserDTO;
import com.example.football_exhibition.dto.UserRequest;
import com.example.football_exhibition.entity.User;
import com.example.football_exhibition.mapper.UserMapper;
import com.example.football_exhibition.repository.UserRepository;
import com.example.football_exhibition.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public UserDTO create(UserDTO dto) {
        User u = userMapper.toEntity(dto);
        u.setPassword(passwordEncoder.encode(u.getPassword()));
        userRepository.save(u);
        return userMapper.toDto(u);
    }

    @Override
    public Optional<UserDTO> findById(String id) {
        return userRepository.findById(id).map(userMapper::toDto);
    }

    @Override
    public UserDTO getById(String id) {
        return userMapper.toDto(userRepository.findById(id).orElseThrow());
    }

    @Override
    public List<UserDTO> findAll() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public Page<UserDTO> findAll(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toDto);
    }

    @Override
    public UserDTO update(String id, UserDTO dto) {
        User dbUser = userRepository.findById(id).orElseThrow();
        dbUser.setFirstName(dto.getFirstName());
        dbUser.setLastName(dto.getLastName());
        dbUser.setEmail(dto.getEmail());
        dbUser.setRole(dto.getRole());
        dbUser.setLastModifiedDate(LocalDateTime.now());
        userRepository.save(dbUser);
        return userMapper.toDto(dbUser);
    }

    @Override
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }

    @Override
    public boolean existsById(String id) {
        return userRepository.existsById(id);
    }

    @Override
    public long count() {
        return userRepository.count();
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public UserDTO createUser(UserRequest request) {
        User user = userMapper.toEntity(userMapper.toDto(request));
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    @Override
    public UserDTO updateUser(String id, UserRequest request) {
        User user = userRepository.findById(id).orElseThrow();
        if (request.getPassword() != null && !request.getPassword().isBlank()) {
            user.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        user.setEmail(request.getEmail());
        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setRole(request.getRole());
        user.setLastModifiedDate(LocalDateTime.now());
        userRepository.save(user);
        return userMapper.toDto(user);
    }

    @Override
    public void increaseFailedAttempts(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.setFailedAttempts(user.getFailedAttempts() + 1);
            if (user.getFailedAttempts() >= MAX_FAILED_ATTEMPTS) {
                user.setAccountNonLocked(false);
                user.setLockTime(LocalDateTime.now());
            }
            userRepository.save(user);
        });
    }

    @Override
    public void resetFailedAttempts(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.setFailedAttempts(0);
            user.setLockTime(null);
            userRepository.save(user);
        });
    }

    @Override
    public void lockUser(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.setAccountNonLocked(false);
            user.setLockTime(LocalDateTime.now());
            userRepository.save(user);
        });
    }

    @Override
    public void unlockUser(String username) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.setAccountNonLocked(true);
            user.setLockTime(null);
            user.setFailedAttempts(0);
            userRepository.save(user);
        });
    }

    @Override
    public boolean unlockWhenTimeExpired(String username) {
        Optional<User> opt = userRepository.findByUsername(username);
        if (opt.isEmpty()) return false;
        User user = opt.get();
        if (!user.isAccountNonLocked() && user.getLockTime() != null) {
            if (user.getLockTime().plusHours(LOCK_TIME_HOURS).isBefore(LocalDateTime.now())) {
                user.setAccountNonLocked(true);
                user.setLockTime(null);
                user.setFailedAttempts(0);
                userRepository.save(user);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean isAccountLocked(String username) {
        return userRepository.findByUsername(username).map(u -> !u.isAccountNonLocked()).orElse(false);
    }

    @Override
    public List<UserDTO> findByRole(String role) {
        return userRepository.findByRole(role).stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public PagedResponse<UserDTO> findUsersWithPagination(int page, int size, String sortBy,
                                                          Sort.Direction direction, String role,
                                                          Boolean locked, String search) {
        Pageable pageable = PageRequest.of(page, size, direction, sortBy);
        Page<User> userPage;

        if (role != null) {
            userPage = userRepository.findByRole(role, pageable);
        } else if (locked != null && locked) {
            userPage = userRepository.findLockedUsers(pageable);
        } else if (search != null) {
            userPage = userRepository.findByUsernameContainingIgnoreCase(search, pageable);
        } else {
            userPage = userRepository.findAll(pageable);
        }

        List<UserDTO> dtos = userPage.getContent().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());

        return PagedResponse.of(dtos, page, size, userPage.getTotalElements(), sortBy, direction.name());
    }

    @Override
    public List<UserDTO> findLockedUsers() {
        return userRepository.findLockedUsers().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<UserDTO> findInactiveUsers(int days) {
        // Implementation for inactive users logic
        return List.of();
    }

    @Override
    public void changePassword(String username, String oldPassword, String newPassword) {
        userRepository.findByUsername(username).ifPresent(user -> {
            if (passwordEncoder.matches(oldPassword, user.getPassword())) {
                user.setPassword(passwordEncoder.encode(newPassword));
                userRepository.save(user);
            } else {
                throw new IllegalArgumentException("Old password does not match.");
            }
        });
    }

    @Override
    public void resetPassword(String username, String newPassword) {
        userRepository.findByUsername(username).ifPresent(user -> {
            user.setPassword(passwordEncoder.encode(newPassword));
            userRepository.save(user);
        });
    }

    @Override
    public boolean isPasswordInHistory(String username, String password) {
        // Implementation for password history check
        return false;
    }

    @Override
    public long countByRole(String role) {
        return userRepository.countByRole(role);
    }

    @Override
    public long countLockedUsers() {
        return userRepository.countByAccountNonLockedFalse();
    }

    @Override
    public long countInactiveUsers() {
        return 0;
    }
}
