package com.assignment.sn.controller;

import com.assignment.sn.dto.request.PostRequest;
import com.assignment.sn.dto.response.PostResponse;
import com.assignment.sn.service.post.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/posts")
@RequiredArgsConstructor
public class PostController {

    private final PostService postService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<PostResponse> createPost(@RequestBody PostRequest postRequest) throws Exception {
        return ResponseEntity.ok(postService.createPost(postRequest));
    }
}
