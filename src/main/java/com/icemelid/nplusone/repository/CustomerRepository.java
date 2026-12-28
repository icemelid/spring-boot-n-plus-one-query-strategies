
package com.icemelid.nplusone.repository;

import com.icemelid.nplusone.domain.entity.Customer;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

import com.icemelid.nplusone.dto.CustomerOrderSummaryDto;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {


        @Query("""
                SELECT DISTINCT c
                FROM Customer c
                LEFT JOIN FETCH c.orders
                """)
        List<Customer> findAllWithOrders();
    
        @EntityGraph(attributePaths = {"orders"})
        @Query("SELECT c FROM Customer c")
        List<Customer> findAllWithOrdersUsingEntityGraph();    


        @Query("""
        SELECT new com.icemelid.nplusone.dto.CustomerOrderSummaryDto(
                c.name,
                COUNT(o)
        )
        FROM Customer c
        LEFT JOIN c.orders o
        GROUP BY c.id, c.name
        ORDER BY c.id
        """)
        List<CustomerOrderSummaryDto> findCustomerOrderSummaries();

}
