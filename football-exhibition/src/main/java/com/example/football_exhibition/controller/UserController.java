package com.example.football_exhibition.controller;

import com.example.football_exhibition.dto.PagedResponse;
import com.example.football_exhibition.dto.UserDTO;
import com.example.football_exhibition.dto.UserRequest;
import com.example.football_exhibition.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
@PreAuthorize("hasRole('ADMIN')")
public class UserController {

    private final UserService userService;

    @GetMapping
    public ResponseEntity<PagedResponse<UserDTO>> getAllUsers(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "20") int size,
            @RequestParam(defaultValue = "username") String sortBy,
            @RequestParam(defaultValue = "ASC") String sortDirection,
            @RequestParam(required = false) String role,
            @RequestParam(required = false) Boolean locked,
            @RequestParam(required = false) String search) {

        Sort.Direction direction = Sort.Direction.fromString(sortDirection);
        PagedResponse<UserDTO> users = userService.findUsersWithPagination(
                page, size, sortBy, direction, role, locked, search);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDTO> getUser(@PathVariable String id) {
        return userService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserDTO> createUser(@Valid @RequestBody UserRequest request) {
        UserDTO user = userService.createUser(request);
        return ResponseEntity.ok(user);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserDTO> updateUser(@PathVariable String id,
                                              @Valid @RequestBody UserRequest request) {
        UserDTO user = userService.updateUser(id, request);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable String id) {
        userService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/role/{role}")
    public ResponseEntity<List<UserDTO>> getUsersByRole(@PathVariable String role) {
        List<UserDTO> users = userService.findByRole(role);
        return ResponseEntity.ok(users);
    }

    @GetMapping("/locked")
    public ResponseEntity<List<UserDTO>> getLockedUsers() {
        List<UserDTO> users = userService.findLockedUsers();
        return ResponseEntity.ok(users);
    }

    @PostMapping("/{username}/unlock")
    public ResponseEntity<Void> unlockUser(@PathVariable String username) {
        userService.unlockUser(username);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{username}/lock")
    public ResponseEntity<Void> lockUser(@PathVariable String username) {
        userService.lockUser(username);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{username}/reset-password")
    public ResponseEntity<Void> resetPassword(@PathVariable String username,
                                              @RequestBody String newPassword) {
        userService.resetPassword(username, newPassword);
        return ResponseEntity.ok().build();
    }
}
