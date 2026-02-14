package com.assignment.sn.repository;

import com.assignment.sn.entity.Follower;
import com.assignment.sn.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FollowerRepository extends JpaRepository<Follower,Long> {

    @Query(value = "FROM Follower AS fu WHERE fu.userId=:userId AND fu.followerId=:followerId")
    public Optional<Friend> findFollowerByUserIdAndFollowerId(@Param("userId") Integer userId, @Param("followerId") Integer friendId);
}
