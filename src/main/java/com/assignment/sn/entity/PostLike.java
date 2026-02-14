package com.assignment.sn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "post_like")
public class PostLike extends BaseEntity{

    @Column(name = "likeUserId")
    private Integer likeUserId;

    @Column(name = "postId")
    private Integer postId;

    @Column(name = "likeCount")
    private Integer likeCount;
}
