package fsa.cls.order.adapter.outbound.persistence;

import fsa.cls.order.domain.order.entity.Customer;
import fsa.cls.order.domain.order.entity.Item;
import fsa.cls.order.domain.order.entity.Order;
import fsa.cls.order.domain.order.entity.OrderItems;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderRepositoryAdapterTest {

    private final OrderRepositoryAdapter repositoryAdapter = new OrderRepositoryAdapter();

    @Test
    @DisplayName("Should save and return order")
    void shouldSaveAndReturnOrder() {
        Customer customer = Customer.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .build();

        OrderItems orderItem = OrderItems.builder()
                .item(Item.builder()
                        .itemId("I001")
                        .itemName("Laptop")
                        .price(Double.valueOf(1000))
                        .build())
                .quantity(1)
                .build();

        Order order = Order.create(customer, List.of(orderItem));

        Order savedOrder = repositoryAdapter.save(order);

        assertNotNull(savedOrder);
        assertEquals(order.getOrderId(), savedOrder.getOrderId());
        assertEquals(order.getCustomer().getCustomerId(), savedOrder.getCustomer().getCustomerId());
        assertEquals(0, order.getTotalAmount().compareTo(savedOrder.getTotalAmount()));
    }
}