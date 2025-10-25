package com.Subscription.Manager.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Subscription.Manager.entity.Subscription;

public interface SubscriptionRepository extends JpaRepository<Subscription, Long> {
}
