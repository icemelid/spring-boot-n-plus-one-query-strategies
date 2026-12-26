
package com.icemelid.nplusone.config;

import com.icemelid.nplusone.domain.entity.Customer;
import com.icemelid.nplusone.domain.entity.Order;
import com.icemelid.nplusone.domain.entity.OrderItem;

import jakarta.persistence.EntityManager;

import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.PlatformTransactionManager;
import org.springframework.transaction.support.TransactionTemplate;

import java.math.BigDecimal;

@Configuration
public class DataInitializer {

    @Bean
    ApplicationRunner initializeDatabase(
            EntityManager entityManager,
            PlatformTransactionManager transactionManager) {

        TransactionTemplate transactionTemplate =
                new TransactionTemplate(transactionManager);

        return args -> transactionTemplate.executeWithoutResult(status ->
                initializeData(entityManager)
        );
    }

    private void initializeData(EntityManager entityManager) {

        for (int customerIndex = 1; customerIndex <= 5; customerIndex++) {

            Customer customer = new Customer(
                    "Customer " + customerIndex,
                    "customer" + customerIndex + "@example.com"
            );

            entityManager.persist(customer);

            for (int orderIndex = 1; orderIndex <= 3; orderIndex++) {

                Order order = new Order(
                        "ORD-" + customerIndex + "-" + orderIndex,
                        customer
                );

                order.addItem(new OrderItem(
                        "Laptop",
                        1,
                        new BigDecimal("899.99")
                ));

                order.addItem(new OrderItem(
                        "Mouse",
                        2,
                        new BigDecimal("24.99")
                ));

                entityManager.persist(order);
            }
        }

        entityManager.flush();

        System.out.println("======================================");
        System.out.println("TEST DATA INITIALIZED");
        System.out.println("Customers: 5");
        System.out.println("Orders: 15");
        System.out.println("Order Items: 30");
        System.out.println("======================================");
    }
}
