package com.eclepis.app.repository;

import com.eclepis.app.model.Contact;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ContactRepository extends JpaRepository<Contact, Long> {
    // custom queries if needed
}
