
package com.icemelid.nplusone.service.strategy;

import com.icemelid.nplusone.domain.entity.Customer;
import com.icemelid.nplusone.repository.CustomerRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BatchSizeService {

    private final CustomerRepository customerRepository;

    public BatchSizeService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public void execute() {

        System.out.println("\n========== BATCH SIZE ==========");

        List<Customer> customers = customerRepository.findAll();

        for (Customer customer : customers) {

            System.out.println(
                    "Customer: " + customer.getName()
                    + " | Orders: " + customer.getOrders().size()
            );
        }

        System.out.println("================================\n");
    }
}
