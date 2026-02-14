package com.assignment.sn.repository;

import com.assignment.sn.entity.PostLike;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PostLikeRepository extends JpaRepository<PostLike,Long> {

    @Query(value = "FROM PostLike AS pl WHERE pl.likeUserId=:likeUserId AND pl.postId=:postId")
    public Optional<PostLike> findByLikeUserIdAndPostId(@Param("likeUserId") Integer userId, @Param("postId") Integer postId);


}
