package com.assignment.fullstack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assignment.fullstack.model.Subscriber;

public interface SubscriberRepository extends JpaRepository<Subscriber, Long> {
}
