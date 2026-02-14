package com.assignment.sn.controller;

import com.assignment.sn.dto.response.FollowerResponse;
import com.assignment.sn.dto.response.MakeFriendResponse;
import com.assignment.sn.service.network.NetworkService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
public class NetworkController {

    private final NetworkService networkService;

    @PostMapping(value = "/users/{userId}/friends/{friendId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<MakeFriendResponse> makeFriendRequest(@PathVariable Integer userId, @PathVariable Integer friendId) throws Exception {
        return ResponseEntity.ok(networkService.makeFriendRequest(userId, friendId));
    }

    @PostMapping(value = "/users/{userId}/followers/{followerId}")
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<FollowerResponse> followUser(@PathVariable Integer userId, @PathVariable Integer followerId) throws Exception {
        return ResponseEntity.ok(networkService.followUser(userId, followerId));
    }
}
