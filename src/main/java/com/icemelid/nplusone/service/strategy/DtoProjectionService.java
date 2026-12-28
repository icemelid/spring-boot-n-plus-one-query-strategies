
package com.icemelid.nplusone.service.strategy;

import com.icemelid.nplusone.dto.CustomerOrderSummaryDto;
import com.icemelid.nplusone.repository.CustomerRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DtoProjectionService {

    private final CustomerRepository customerRepository;

    public DtoProjectionService(
            CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Transactional(readOnly = true)
    public void execute() {

        System.out.println("\n========== DTO PROJECTION ==========");

        List<CustomerOrderSummaryDto> summaries =
                customerRepository.findCustomerOrderSummaries();

        for (CustomerOrderSummaryDto summary : summaries) {

            System.out.println(
                    "Customer: " + summary.getCustomerName()
                    + " | Orders: " + summary.getOrderCount()
            );
        }

        System.out.println("====================================\n");
    }
}
