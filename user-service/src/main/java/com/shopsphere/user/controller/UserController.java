package com.shopsphere.user.controller;

import com.shopsphere.user.model.UserProfile;
import com.shopsphere.user.repository.UserProfileRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserProfileRepository repository;

    public UserController(UserProfileRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserProfile> getUser(@PathVariable String id) {
        return repository.findById(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<UserProfile> upsertUser(@RequestBody UserProfile profile) {
        return ResponseEntity.status(HttpStatus.CREATED).body(repository.save(profile));
    }
}
