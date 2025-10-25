package com.Subscription.Manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Subscription.Manager.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {
}
