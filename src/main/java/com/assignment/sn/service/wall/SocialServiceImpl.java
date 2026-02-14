package com.assignment.sn.service.wall;

import com.assignment.sn.dto.response.LikeResponse;
import com.assignment.sn.dto.response.UnlikeResponse;
import com.assignment.sn.dto.response.WallResponse;
import com.assignment.sn.entity.Post;
import com.assignment.sn.entity.PostLike;
import com.assignment.sn.repository.PostLikeRepository;
import com.assignment.sn.repository.PostRepository;
import jakarta.persistence.Tuple;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class SocialServiceImpl implements SocialService {

    private final PostLikeRepository postLikeRepository;
    private final PostRepository postRepository;

    @Override
    @Transactional
    public List<WallResponse> getAllPostToWall(Integer userId) throws Exception {
        ArrayList<WallResponse> posts = new ArrayList<WallResponse>();
        List<Tuple> resultList = postRepository.getAllPostsByUserId(userId);
        if (!resultList.isEmpty()) {
            resultList.forEach(post -> {
                WallResponse wallResponse = new WallResponse();
                wallResponse.setUserFullName((String) post.get("fullName"));
                wallResponse.setText((String) post.get("text"));
                wallResponse.setPostedOn(String.valueOf(post.get("postedOn")));
                wallResponse.setLikeCount(String.valueOf(post.get("likeCount")==null?"0":post.get("likeCount")));
                posts.add(wallResponse);
            });
        }
        log.info("posts" + posts.size());
        return posts;
    }

    @Override
    @Transactional
    public LikeResponse postLike(Integer likeUserId, Integer postId) throws Exception {
        LikeResponse likeResponse = new LikeResponse();
        Optional<PostLike> optionalPostLike = postLikeRepository.findByLikeUserIdAndPostId(likeUserId, postId);
        Optional<Post> existingPost = postRepository.findByPostId(postId);
        if (existingPost.isPresent()) {
            if (optionalPostLike.isPresent() && optionalPostLike.get().getLikeCount() == 0) {
                PostLike postLike = optionalPostLike.get();
                postLike.setLikeCount(1);
                postLike.setLikeUserId(likeUserId);
                postLike.setPostId(postId);
                PostLike likePost = postLikeRepository.save(postLike);
                likeResponse.setMessage("post Liked");
                log.info("post Liked" + likePost.getId());
            }
            if (!optionalPostLike.isPresent()) {
                PostLike postLike = new PostLike();
                postLike.setLikeCount(1);
                postLike.setLikeUserId(likeUserId);
                postLike.setPostId(postId);
                PostLike likePost = postLikeRepository.save(postLike);
                likeResponse.setMessage("post Liked");
                log.info("post Liked" + likePost.getId());
            }
        }
        return likeResponse;
    }

    @Override
    @Transactional
    public UnlikeResponse postUnlike(Integer unlikeUserId, Integer postId) throws Exception {
        UnlikeResponse unLikeResponse = new UnlikeResponse();
        Optional<PostLike> optionalPostLike = postLikeRepository.findByLikeUserIdAndPostId(unlikeUserId, postId);
        Optional<Post> optionalPost = postRepository.findByPostId(postId);
        if (optionalPostLike.isPresent() && optionalPost.isPresent()) {
            PostLike existingPostLike = optionalPostLike.get();
            if (existingPostLike.getLikeCount() > 0) {
                existingPostLike.setLikeCount(existingPostLike.getLikeCount() - 1);
                PostLike unlikePost = postLikeRepository.save(existingPostLike);
                unLikeResponse.setMessage("post Unliked");
                log.info("post Unliked" + unlikePost.getId());
            }
        }
        return unLikeResponse;
    }
}
