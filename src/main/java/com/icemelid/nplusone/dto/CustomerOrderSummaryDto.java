
package com.icemelid.nplusone.dto;

public class CustomerOrderSummaryDto {

    private final String customerName;
    private final Long orderCount;

    public CustomerOrderSummaryDto(
            String customerName,
            Long orderCount) {
        this.customerName = customerName;
        this.orderCount = orderCount;
    }

    public String getCustomerName() {
        return customerName;
    }

    public Long getOrderCount() {
        return orderCount;
    }
}
