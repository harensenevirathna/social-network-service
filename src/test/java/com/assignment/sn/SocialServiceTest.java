package com.assignment.sn;

import com.assignment.sn.dto.response.LikeResponse;
import com.assignment.sn.dto.response.UnlikeResponse;
import com.assignment.sn.dto.response.WallResponse;
import com.assignment.sn.service.wall.SocialService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
public class SocialServiceTest {

    @MockBean
    private SocialService socialService;

    @Test
    public void getAllPostToWallTest() throws Exception {
        Integer userId = 1;
        ArrayList<WallResponse> expectedResult = new ArrayList<WallResponse>();

        WallResponse wallResponse = new WallResponse();
        wallResponse.setUserFullName("Alice Norton");
        wallResponse.setText("Have a nice Day");
        wallResponse.setPostedOn("2024-04-28 21:44:59.538");
        wallResponse.setLikeCount("1");
        expectedResult.add(wallResponse);

        Mockito.when(socialService.getAllPostToWall(userId)).thenReturn(expectedResult);
        List<WallResponse> actualResult = socialService.getAllPostToWall(userId);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void postLikeTest() throws Exception {
        LikeResponse expectedResult = new LikeResponse();

        Integer likeUserId = 1;
        Integer postId = 1;

        expectedResult.setMessage("post Liked");

        Mockito.when(socialService.postLike(likeUserId, postId)).thenReturn(expectedResult);
        LikeResponse actualResult = socialService.postLike(likeUserId, postId);
        assertEquals(expectedResult, actualResult);
    }

    @Test
    public void postUnlikeTest() throws Exception {
        UnlikeResponse expectedResult = new UnlikeResponse();

        Integer unlikeUserId = 1;
        Integer postId = 1;

        expectedResult.setMessage("post Unliked");

        Mockito.when(socialService.postUnlike(unlikeUserId, postId)).thenReturn(expectedResult);
        UnlikeResponse actualResult = socialService.postUnlike(unlikeUserId, postId);
        assertEquals(expectedResult, actualResult);
    }
}
