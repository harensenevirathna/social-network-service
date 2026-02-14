package com.assignment.sn;

import com.assignment.sn.dto.request.PostRequest;
import com.assignment.sn.dto.response.PostResponse;
import com.assignment.sn.service.post.PostService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.assertEquals;

@RunWith(SpringRunner.class)
public class PostServiceTest {

    @MockBean
    private PostService postService;

    @Test
    public void createPostTest() throws Exception{
        PostResponse expectedResult = new PostResponse();

        PostRequest postRequest = new PostRequest();
        postRequest.setUserId(1);
        postRequest.setText("Have a Good Day Friends");
        postRequest.setVisibility("public");

        expectedResult.setPostId(1L);

        Mockito.when(postService.createPost(postRequest)).thenReturn(expectedResult);
        PostResponse actualResult = postService.createPost(postRequest);
        assertEquals(expectedResult, actualResult);
    }
}
