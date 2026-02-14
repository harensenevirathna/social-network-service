package com.assignment.sn.controller;

import com.assignment.sn.dto.response.LikeResponse;
import com.assignment.sn.dto.response.UnlikeResponse;
import com.assignment.sn.dto.response.WallResponse;
import com.assignment.sn.service.wall.SocialService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/walls")
@RequiredArgsConstructor
@CrossOrigin("*")
public class SocialController {

    private final SocialService socialService;

    @GetMapping(value = "/{userId}")
    public ResponseEntity<List<WallResponse>> getAllPostToWall(@PathVariable Integer userId) throws Exception {
        return ResponseEntity.ok(socialService.getAllPostToWall(userId));
    }

    @PatchMapping(value ="/like/{postId}/{likeUserId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<LikeResponse> postLike(@PathVariable Integer likeUserId,@PathVariable Integer postId) throws Exception {
        return ResponseEntity.ok(socialService.postLike(likeUserId,postId));
    }

    @PatchMapping(value ="/unlike/{postId}/{unlikeUserId}")
    @ResponseStatus(HttpStatus.OK)
    public ResponseEntity<UnlikeResponse> postUnlike(@PathVariable Integer unlikeUserId, @PathVariable Integer postId) throws Exception {
        return ResponseEntity.ok(socialService.postUnlike(unlikeUserId,postId));
    }
}
