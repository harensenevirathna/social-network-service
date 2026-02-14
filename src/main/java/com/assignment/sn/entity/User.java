package com.assignment.sn.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Data;


@Entity
@Data
@Table(name = "users")
public class User extends BaseEntity{

    @Column(name = "fullName")
    private String fullName;

}
