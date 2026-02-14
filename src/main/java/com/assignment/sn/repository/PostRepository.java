package com.assignment.sn.repository;

import com.assignment.sn.entity.Post;
import jakarta.persistence.Tuple;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PostRepository extends JpaRepository<Post,Long> {

    @Query(value = "SELECT p FROM Post AS p WHERE p.id=:postId")
    public Optional<Post> findByPostId(@Param("postId") Integer postId);

    @Query(value = "SELECT u.fullName AS fullName, p.text AS text, p.postedOn AS postedOn, pol.likeCount AS likeCount FROM Post AS p INNER JOIN User as u ON u.id=p.userId LEFT JOIN PostLike as pol ON p.id=pol.postId WHERE p.userId=:userId GROUP BY p.id ORDER BY p.postedOn DESC")
    public List<Tuple> getAllPostsByUserId(@Param("userId") Integer userId);
}
