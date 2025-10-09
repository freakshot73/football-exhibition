package com.example.football_exhibition.service;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.dto.UserDTO;
import com.example.football_exhibition.dto.UserRequest;
import com.example.football_exhibition.entity.User;
import org.springframework.data.domain.Sort;

import java.util.List;
import java.util.Optional;

public interface UserService extends BaseService<UserDTO, String> {
    Optional<User> findByUsername(String username);
    UserDTO createUser(UserRequest request);
    UserDTO updateUser(String id, UserRequest request);
    void increaseFailedAttempts(String username);
    void resetFailedAttempts(String username);
    void lockUser(String username);
    void unlockUser(String username);
    boolean unlockWhenTimeExpired(String username);
    boolean isAccountLocked(String username);
    List<UserDTO> findByRole(String role);
    PagedResponse<UserDTO> findUsersWithPagination(int page, int size, String sortBy,
                                                   Sort.Direction direction, String role,
                                                   Boolean locked, String search);
    List<UserDTO> findLockedUsers();
    List<UserDTO> findInactiveUsers(int days);
    void changePassword(String username, String oldPassword, String newPassword);
    void resetPassword(String username, String newPassword);
    boolean isPasswordInHistory(String username, String password);
    long countByRole(String role);
    long countLockedUsers();
    long countInactiveUsers();
    int MAX_FAILED_ATTEMPTS = 3;
    int LOCK_TIME_HOURS = 24;
    int PASSWORD_HISTORY_SIZE = 5;
}
