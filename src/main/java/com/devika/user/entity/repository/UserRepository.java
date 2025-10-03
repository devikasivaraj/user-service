package com.devika.user.entity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.devika.user.entity.User;

public interface UserRepository extends JpaRepository<User, Integer> {

}
