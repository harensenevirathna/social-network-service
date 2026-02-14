package com.assignment.sn.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

@Entity
@Data
@Table(name = "posts")
public class Post extends BaseEntity{

    @Column(name = "userId")
    private Integer userId;

    @Column(name = "text")
    private String text;

    @Column(name = "visibility")
    private String visibility;

    @Column(name = "postedOn")
    @Temporal(TemporalType.TIMESTAMP)
    private Date postedOn;
}
