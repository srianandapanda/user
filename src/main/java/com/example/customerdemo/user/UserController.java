package com.example.customerdemo.user;

import javax.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.example.customerdemo.user.dto.UserCreateRequest;
import com.example.customerdemo.user.dto.UserUpdateRequest;
import com.example.customerdemo.user.dto.UserResponse;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/user-details")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<String> create(@Valid @RequestBody UserCreateRequest request) {
        User toSave = new User();
        toSave.setName(request.getName());
        toSave.setEmail(request.getEmail());
        toSave.setAge(request.getAge());
        toSave.setPhone_number(request.getPhone_number());
        toSave.setPassword(request.getPassword());
        userService.createUser(toSave);
        return ResponseEntity.status(HttpStatus.CREATED).body("Submitted successfully.");
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAll(@RequestParam(value = "q", required = false) String q) {
        List<User> users = userService.search(q);
        List<UserResponse> responses = users.stream()
                .map(u -> new UserResponse(u.getId(), u.getName(), u.getEmail(), u.getAge(), u.getPhone_number()))
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> update(@PathVariable Long id, @Valid @RequestBody UserUpdateRequest request) {
        User updates = new User();
        updates.setName(request.getName());
        updates.setEmail(request.getEmail());
        updates.setAge(request.getAge());
        updates.setPhone_number(request.getPhone_number());
        updates.setPassword(request.getPassword());
        User saved = userService.updateUser(id, updates);
        return ResponseEntity.ok(new UserResponse(saved.getId(), saved.getName(), saved.getEmail(), saved.getAge(), saved.getPhone_number()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        userService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
} 