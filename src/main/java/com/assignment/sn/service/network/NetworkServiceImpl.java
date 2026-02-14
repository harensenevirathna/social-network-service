package com.assignment.sn.service.network;

import com.assignment.sn.dto.response.FollowerResponse;
import com.assignment.sn.dto.response.MakeFriendResponse;
import com.assignment.sn.entity.Follower;
import com.assignment.sn.entity.Friend;
import com.assignment.sn.repository.FollowerRepository;
import com.assignment.sn.repository.FriendRepository;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@AllArgsConstructor
@Slf4j
public class NetworkServiceImpl implements NetworkService {

    private final FriendRepository friendRepository;
    private final FollowerRepository followerRepository;

    @Override
    @Transactional
    public MakeFriendResponse makeFriendRequest(Integer userId, Integer friendId) throws Exception {
        MakeFriendResponse makeFriendResponse = new MakeFriendResponse();
        Optional<Friend> existingFriend = friendRepository.findMakeFriendByUserIdAndFriendId(userId, friendId);
        if (!existingFriend.isPresent()) {
            Friend friend = new Friend();
            friend.setUserId(userId);
            friend.setFriendId(friendId);
            Friend saveFriend = friendRepository.save(friend);
            makeFriendResponse.setMessage("Successfully completed the operation.");
            log.info("Friend request created" + saveFriend.getId());
        }

        return makeFriendResponse;
    }

    @Override
    @Transactional
    public FollowerResponse followUser(Integer userId, Integer followerId) throws Exception {
        FollowerResponse followerResponse = new FollowerResponse();
        Optional<Friend> existingfollower = followerRepository.findFollowerByUserIdAndFollowerId(userId, followerId);
        if (!existingfollower.isPresent()) {
            Follower follower = new Follower();
            follower.setUserId(userId);
            follower.setFollowerId(followerId);
            Follower saveFollower = followerRepository.save(follower);
            followerResponse.setMessage("Successfully completed the operation.");
            log.info("user Followered" + saveFollower.getId());
        }
        return followerResponse;
    }
}
