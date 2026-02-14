package com.assignment.sn.controller;

import com.assignment.sn.dto.request.UserRequest;
import com.assignment.sn.dto.response.UserResponse;
import com.assignment.sn.service.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<UserResponse> create(@RequestBody UserRequest userRequest) throws Exception{
       return ResponseEntity.ok(userService.create(userRequest));
    }
}
