package com.assignment.fullstack.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.assignment.fullstack.model.Contact;

public interface ContactRepository extends JpaRepository<Contact, Long> {
}
