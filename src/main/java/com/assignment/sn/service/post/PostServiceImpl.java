package com.assignment.sn.service.post;

import com.assignment.sn.dto.request.PostRequest;
import com.assignment.sn.dto.response.PostResponse;
import com.assignment.sn.entity.Post;
import com.assignment.sn.repository.PostRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
@AllArgsConstructor
@Slf4j
public class PostServiceImpl implements PostService{

    private final PostRepository postRepository;

    @Override
    @Transactional
    public PostResponse createPost(PostRequest postRequest) throws Exception{
        PostResponse postResponse = new PostResponse();
        Post post = new Post();
        post.setUserId(postRequest.getUserId());
        post.setText(postRequest.getText());
        post.setVisibility(postRequest.getVisibility());
        post.setPostedOn(new Date());
        Post createdPost = postRepository.save(post);
        postResponse.setPostId(createdPost.getId());
        log.info("post created" + createdPost.getId());
        return postResponse;
    }
}
