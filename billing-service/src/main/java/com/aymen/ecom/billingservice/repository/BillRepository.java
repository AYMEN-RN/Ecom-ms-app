package com.aymen.ecom.billingservice.repository;

import com.aymen.ecom.billingservice.entities.Bill;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BillRepository extends JpaRepository<Bill, Long> {
}
