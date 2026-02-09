package com.app.ecomApp.controller;

import com.app.ecomApp.dto.UserRequest;
import com.app.ecomApp.dto.UserResponse;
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
    public ResponseEntity<List<UserResponse>> getAllUsers()
    {
        return ResponseEntity.ok().body(userService.fetchAllUsers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUser(@PathVariable long id)
    {
        return userService.fetchUser(id)!=null?ResponseEntity.ok(userService.fetchUser(id)):ResponseEntity.notFound().build();
    }

    @PostMapping()
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest user)
    {
        return ResponseEntity.ok(userService.addUser(user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> upadteUser(@PathVariable long id,@RequestBody UserRequest updatedUser)
    {
        return userService.updateUser(id,updatedUser)?
                ResponseEntity.ok("user updated successfully"):
                ResponseEntity.notFound().build();
    }
}
