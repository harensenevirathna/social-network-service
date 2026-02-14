package com.assignment.sn.service.wall;

import com.assignment.sn.dto.response.LikeResponse;
import com.assignment.sn.dto.response.UnlikeResponse;
import com.assignment.sn.dto.response.WallResponse;

import java.util.List;

public interface SocialService {

    public List<WallResponse> getAllPostToWall(Integer userId) throws Exception;

    public LikeResponse postLike(Integer likeUserId, Integer postId) throws Exception;

    public UnlikeResponse postUnlike(Integer unlikeUserId, Integer postId) throws Exception;
}
