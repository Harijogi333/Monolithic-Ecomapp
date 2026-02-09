package com.app.ecomApp.controller;

import com.app.ecomApp.model.User;
import com.app.ecomApp.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    @GetMapping()
    public ResponseEntity<List<User>> getAllUsers()
    {
        return ResponseEntity.ok().body(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getUser(@PathVariable long id)
    {
        return userService.fetchUser(id)
                .map(ResponseEntity::ok)
                .orElseGet(()->ResponseEntity.notFound().build());
    }

    @PostMapping()
    public ResponseEntity<User> createUser(@RequestBody User user)
    {
        return ResponseEntity.ok(userService.addUser(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> upadteUser(@PathVariable long id,@RequestBody User updatedUser)
    {
        return userService.updateUser(id,updatedUser)?
                ResponseEntity.ok("user updated successfully"):
                ResponseEntity.notFound().build();
    }
}
