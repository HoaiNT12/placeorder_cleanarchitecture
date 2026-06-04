package fsa.cls.order.domain.order.entity;

import fsa.cls.order.domain.order.exception.InvalidOrderException;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Order {
    private String orderId;
    private Customer customer;
    private List<OrderItems> orderItems;
    private Double totalAmount;

    public static Order create(Customer customer, List<OrderItems> orderItems) {
        validate(customer, orderItems);

        double total = orderItems.stream()
                .mapToDouble(OrderItems::getSubTotal)
                .sum();

        return Order.builder()
                .orderId(UUID.randomUUID().toString())
                .customer(customer)
                .orderItems(orderItems)
                .totalAmount(total)
                .build();
    }

    private static void validate(Customer customer, List<OrderItems> orderItems) {
        if (customer == null) {
            throw new InvalidOrderException("Customer must not be null");
        }

        if (customer.getCustomerId() == null || customer.getCustomerId().isBlank()) {
            throw new InvalidOrderException("Customer ID must not be blank");
        }

        if (orderItems == null || orderItems.isEmpty()) {
            throw new InvalidOrderException("Order items must not be empty");
        }

        for (OrderItems orderItem : orderItems) {
            if (orderItem.getItem() == null) {
                throw new InvalidOrderException("Item must not be null");
            }

            if (orderItem.getQuantity() == null || orderItem.getQuantity() <= 0) {
                throw new InvalidOrderException("Quantity must be greater than 0");
            }

            if (orderItem.getItem().getPrice() == null || orderItem.getItem().getPrice() < 0) {
                throw new InvalidOrderException("Item price must be greater than or equal to 0");
            }
        }
    }
}