package com.assignment.sn.service.network;

import com.assignment.sn.dto.response.FollowerResponse;
import com.assignment.sn.dto.response.MakeFriendResponse;

public interface NetworkService {

    public MakeFriendResponse makeFriendRequest(Integer userId, Integer friendId) throws Exception;

    public FollowerResponse followUser(Integer userId, Integer followerId) throws Exception;
}
