package fsa.cls.order.application.order.usecase;

import fsa.cls.order.application.order.dto.PlaceOrderCommand;
import fsa.cls.order.application.order.dto.PlaceOrderResult;
import fsa.cls.order.application.order.port.out.OrderRepository;
import fsa.cls.order.domain.order.entity.Order;
import fsa.cls.order.domain.order.exception.InvalidOrderException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class PlaceOrderServiceTest {

    private OrderRepository orderRepository;
    private PlaceOrderService placeOrderService;

    @BeforeEach
    void setUp() {
        orderRepository = mock(OrderRepository.class);
        placeOrderService = new PlaceOrderService(orderRepository);
    }

    @Test
    @DisplayName("Should place order successfully")
    void shouldPlaceOrderSuccessfully() {
        PlaceOrderCommand command = PlaceOrderCommand.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .items(List.of(
                        PlaceOrderCommand.OrderItemCommand.builder()
                                .itemId("I001")
                                .itemName("Laptop")
                                .price(Double.valueOf(1000))
                                .quantity(2)
                                .build(),
                        PlaceOrderCommand.OrderItemCommand.builder()
                                .itemId("I002")
                                .itemName("Mouse")
                                .price(Double.valueOf(50))
                                .quantity(1)
                                .build()
                ))
                .build();

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        PlaceOrderResult result = placeOrderService.placeOrder(command);

        assertNotNull(result);
        assertNotNull(result.getOrderId());
        assertEquals("C001", result.getCustomerId());
        assertEquals(0, Double.valueOf(2050).compareTo(result.getTotalAmount()));
        assertEquals("Order placed successfully", result.getMessage());

        verify(orderRepository, times(1)).save(any(Order.class));
    }

    @Test
    @DisplayName("Should save correct order data")
    void shouldSaveCorrectOrderData() {
        PlaceOrderCommand command = PlaceOrderCommand.builder()
                .customerId("C002")
                .customerName("Tran Thi B")
                .items(List.of(
                        PlaceOrderCommand.OrderItemCommand.builder()
                                .itemId("I003")
                                .itemName("Keyboard")
                                .price(Double.valueOf(100))
                                .quantity(3)
                                .build()
                ))
                .build();

        when(orderRepository.save(any(Order.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        placeOrderService.placeOrder(command);

        ArgumentCaptor<Order> captor = ArgumentCaptor.forClass(Order.class);
        verify(orderRepository).save(captor.capture());

        Order savedOrder = captor.getValue();

        assertEquals("C002", savedOrder.getCustomer().getCustomerId());
        assertEquals("Tran Thi B", savedOrder.getCustomer().getCustomerName());
        assertEquals(1, savedOrder.getOrderItems().size());
        assertEquals(0, Double.valueOf(300).compareTo(savedOrder.getTotalAmount()));
    }

    @Test
    @DisplayName("Should throw exception when items are empty")
    void shouldThrowExceptionWhenItemsAreEmpty() {
        PlaceOrderCommand command = PlaceOrderCommand.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .items(List.of())
                .build();

        InvalidOrderException exception = assertThrows(
                InvalidOrderException.class,
                () -> placeOrderService.placeOrder(command)
        );

        assertEquals("Order items must not be empty", exception.getMessage());
        verify(orderRepository, never()).save(any());
    }
}