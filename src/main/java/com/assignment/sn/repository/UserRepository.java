package com.assignment.sn.repository;

import com.assignment.sn.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User,Long> {

    @Query(value = "FROM User AS u WHERE u.fullName=:fullName")
    public Optional<User> findUserByName(@Param("fullName") String fullName);
}
