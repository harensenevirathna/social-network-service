package com.assignment.sn.service.user;

import com.assignment.sn.dto.request.UserRequest;
import com.assignment.sn.dto.response.UserResponse;
import com.assignment.sn.entity.User;
import com.assignment.sn.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    @Transactional
    public UserResponse create(UserRequest userRequest) throws Exception {
        Optional<User> optionalUser = userRepository.findUserByName(userRequest.getFullName());
        UserResponse userResponse = new UserResponse();
        if (!optionalUser.isPresent()) {
            User user = new User();
            user.setFullName(userRequest.getFullName());
            User createUser = userRepository.save(user);
            userResponse.setUserId(createUser.getId());
            log.info("user created" + createUser.getId());
        }
        return userResponse;
    }
}
