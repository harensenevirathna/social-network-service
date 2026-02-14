package com.assignment.sn.repository;

import com.assignment.sn.entity.Friend;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FriendRepository extends JpaRepository<Friend, Long> {

    @Query(value = "FROM Friend AS f WHERE f.userId=:userId AND f.friendId=:friendId")
    public Optional<Friend> findMakeFriendByUserIdAndFriendId(@Param("userId") Integer userId,@Param("friendId") Integer friendId);
}
