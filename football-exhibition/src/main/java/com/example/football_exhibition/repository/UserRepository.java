package com.example.football_exhibition.repository;

import com.example.football_exhibition.entity.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends BaseRepository<User, String> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
    Optional<User> findByEmail(String email);
    boolean existsByEmail(String email);
    List<User> findByRole(String role);
    Page<User> findByRole(String role, Pageable pageable);

    @Query("{ 'accountNonLocked': false }")
    List<User> findLockedUsers();

    @Query("{ 'accountNonLocked': false }")
    Page<User> findLockedUsers(Pageable pageable);

    @Query("{ 'enabled': ?0 }")
    List<User> findByEnabled(boolean enabled);

    @Query("{ 'enabled': ?0 }")
    Page<User> findByEnabled(boolean enabled, Pageable pageable);

    @Query("{ 'failedAttempts': { $gte: ?0 } }")
    List<User> findByFailedAttemptsGreaterThanEqual(int attempts);

    @Query("{ 'lockTime': { $lt: ?0 }, 'accountNonLocked': false }")
    List<User> findUsersToUnlock(LocalDateTime unlockTime);

    @Query("{ 'username': { $regex: ?0, $options: 'i' } }")
    Page<User> findByUsernameContainingIgnoreCase(String username, Pageable pageable);

    long countByRole(String role);
    long countByAccountNonLockedFalse();
    long countByEnabledFalse();
}
