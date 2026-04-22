package com.example.myapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.myapp.model.Invoice;

public interface InvoiceRepository extends JpaRepository<Invoice, Long> {
}
