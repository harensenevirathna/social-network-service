package com.assignment.sn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "followers")
public class Follower extends BaseEntity{

    @Column(name = "userId")
    private Integer userId;

    @Column(name = "followerId")
    private Integer followerId;

}
