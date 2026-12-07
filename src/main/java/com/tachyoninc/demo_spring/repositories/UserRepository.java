package com.tachyoninc.demo_spring.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tachyoninc.demo_spring.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {

}
