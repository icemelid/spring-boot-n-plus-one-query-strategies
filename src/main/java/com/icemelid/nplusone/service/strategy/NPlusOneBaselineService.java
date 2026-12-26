
package com.icemelid.nplusone.service.strategy;

import com.icemelid.nplusone.domain.entity.Customer;
import com.icemelid.nplusone.repository.CustomerRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class NPlusOneBaselineService {

    private final CustomerRepository customerRepository;

    public NPlusOneBaselineService(
            CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public void execute() {

        System.out.println("\n========== N+1 BASELINE ==========");

        List<Customer> customers = customerRepository.findAll();

        for (Customer customer : customers) {

            System.out.println(
                    "Customer: " + customer.getName()
                    + " | Orders: " + customer.getOrders().size()
            );
        }

        System.out.println("==================================\n");
    }
}
