package com.assignment.sn;

import com.assignment.sn.dto.response.FollowerResponse;
import com.assignment.sn.dto.response.MakeFriendResponse;
import com.assignment.sn.service.network.NetworkService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
public class NetworkServiceTest {

    @MockBean
    private NetworkService networkService;

    @Test
    public void makeFriendRequestTest() throws Exception {
        MakeFriendResponse expectedResult = new MakeFriendResponse();
        Integer userId = 1;
        Integer friendId = 1;
        expectedResult.setMessage("Successfully completed the operation.");

        Mockito.when(networkService.makeFriendRequest(userId, friendId)).thenReturn(expectedResult);
        MakeFriendResponse actualResult = networkService.makeFriendRequest(userId, friendId);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void followUserTest() throws Exception {
        FollowerResponse expectedResult = new FollowerResponse();
        Integer userId = 1;
        Integer followerId = 1;
        expectedResult.setMessage("Successfully completed the operation.");

        Mockito.when(networkService.followUser(userId, followerId)).thenReturn(expectedResult);
        FollowerResponse actualResult = networkService.followUser(userId, followerId);
        assertEquals(expectedResult, actualResult);
    }
}
