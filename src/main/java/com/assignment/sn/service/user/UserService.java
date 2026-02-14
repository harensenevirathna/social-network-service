package com.assignment.sn.service.user;

import com.assignment.sn.dto.request.UserRequest;
import com.assignment.sn.dto.response.UserResponse;

public interface UserService {

    public UserResponse create(UserRequest userRequest) throws Exception;
}
