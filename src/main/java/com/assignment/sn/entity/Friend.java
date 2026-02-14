package com.assignment.sn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "friends")
public class Friend extends BaseEntity{

    @Column(name = "userId")
    private Integer userId;

    @Column(name = "friendId")
    private Integer friendId;
}
