
package com.icemelid.nplusone.repository;

import com.icemelid.nplusone.domain.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {
}
