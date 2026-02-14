package com.assignment.sn;

import com.assignment.sn.dto.request.UserRequest;
import com.assignment.sn.dto.response.UserResponse;
import com.assignment.sn.service.user.UserService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
public class UserServiceTest {

    @MockBean
    private UserService userService;

    @Test
    public void createTest() throws Exception {
        UserResponse expectedResult = new UserResponse();

        UserRequest userRequest = new UserRequest();
        userRequest.setFullName("Alice Norton");

        expectedResult.setUserId(1L);

        Mockito.when(userService.create(userRequest)).thenReturn(expectedResult);
        UserResponse actualResult = userService.create(userRequest);
        assertEquals(expectedResult, actualResult);
    }
}
