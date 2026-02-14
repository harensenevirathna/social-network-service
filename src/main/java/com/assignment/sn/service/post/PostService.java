package com.assignment.sn.service.post;

import com.assignment.sn.dto.request.PostRequest;
import com.assignment.sn.dto.response.PostResponse;

public interface PostService {

    public PostResponse createPost(PostRequest postRequest) throws Exception;
}
