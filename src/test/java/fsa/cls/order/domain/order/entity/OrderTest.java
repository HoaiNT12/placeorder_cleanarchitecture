package fsa.cls.order.domain.order.entity;

import fsa.cls.order.domain.order.exception.InvalidOrderException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    @Test
    @DisplayName("Should create order successfully")
    void shouldCreateOrderSuccessfully() {
        Customer customer = Customer.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .build();

        OrderItems item1 = OrderItems.builder()
                .item(Item.builder()
                        .itemId("I001")
                        .itemName("Laptop")
                        .price(Double.valueOf(1000))
                        .build())
                .quantity(2)
                .build();

        OrderItems item2 = OrderItems.builder()
                .item(Item.builder()
                        .itemId("I002")
                        .itemName("Mouse")
                        .price(Double.valueOf(50))
                        .build())
                .quantity(1)
                .build();

        Order order = Order.create(customer, List.of(item1, item2));

        assertNotNull(order);
        assertNotNull(order.getOrderId());
        assertEquals(customer, order.getCustomer());
        assertEquals(0, Double.valueOf(2050).compareTo(order.getTotalAmount()));
    }

    @Test
    @DisplayName("Should throw exception when customer is null")
    void shouldThrowExceptionWhenCustomerIsNull() {
        OrderItems item = OrderItems.builder()
                .item(Item.builder()
                        .itemId("I001")
                        .itemName("Laptop")
                        .price(Double.valueOf(1000))
                        .build())
                .quantity(1)
                .build();

        InvalidOrderException exception = assertThrows(
                InvalidOrderException.class,
                () -> Order.create(null, List.of(item))
        );

        assertEquals("Customer must not be null", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when order items are empty")
    void shouldThrowExceptionWhenOrderItemsAreEmpty() {
        Customer customer = Customer.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .build();

        InvalidOrderException exception = assertThrows(
                InvalidOrderException.class,
                () -> Order.create(customer, List.of())
        );

        assertEquals("Order items must not be empty", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when quantity is invalid")
    void shouldThrowExceptionWhenQuantityInvalid() {
        Customer customer = Customer.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .build();

        OrderItems item = OrderItems.builder()
                .item(Item.builder()
                        .itemId("I001")
                        .itemName("Laptop")
                        .price(Double.valueOf(1000))
                        .build())
                .quantity(0)
                .build();

        InvalidOrderException exception = assertThrows(
                InvalidOrderException.class,
                () -> Order.create(customer, List.of(item))
        );

        assertEquals("Quantity must be greater than 0", exception.getMessage());
    }
}