package com.assignment.fullstack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assignment.fullstack.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}
