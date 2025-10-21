package com.farhan.reactive.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;
import reactor.core.publisher.Flux;

@Slf4j
@RestController
@RequestMapping("/api/users")
public class UserController {

    // Example of returning a single value
    @GetMapping("/{id}")
    public Mono<String> getUserById(@PathVariable String id) {
        // Simulating async logic
        log.info("Getting user with ID: " + id);
        return Mono.just("User with ID: " + id).log();
    }

    // Example of returning a stream of values
    @GetMapping
    public Flux<String> getAllUsers() {
        return Flux.just("Alice", "Bob", "Charlie");
    }

    // Example of accepting a reactive request body
    @PostMapping
    public Mono<String> createUser(@RequestBody Mono<String> userMono) {
        return userMono.map(user -> "Created user: " + user);
    }
}
