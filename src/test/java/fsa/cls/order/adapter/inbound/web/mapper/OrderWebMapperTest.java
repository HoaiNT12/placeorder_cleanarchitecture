package fsa.cls.order.adapter.inbound.web.mapper;

import fsa.cls.order.adapter.inbound.web.request.OrderItemsRequest;
import fsa.cls.order.adapter.inbound.web.request.PlaceOrderRequest;
import fsa.cls.order.adapter.inbound.web.response.PlaceOrderResponse;
import fsa.cls.order.application.order.dto.PlaceOrderCommand;
import fsa.cls.order.application.order.dto.PlaceOrderResult;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderWebMapperTest {

    private final OrderWebMapper mapper = new OrderWebMapper();

    @Test
    @DisplayName("Should map PlaceOrderRequest to PlaceOrderCommand")
    void shouldMapRequestToCommand() {
        OrderItemsRequest itemRequest = OrderItemsRequest.builder()
                .itemId("I001")
                .itemName("Laptop")
                .price(Double.valueOf(1000))
                .quantity(2)
                .build();

        PlaceOrderRequest request = PlaceOrderRequest.builder()
                .customerId("C001")
                .customerName("Nguyen Van A")
                .items(List.of(itemRequest))
                .build();

        PlaceOrderCommand command = mapper.toCommand(request);

        assertNotNull(command);
        assertEquals("C001", command.getCustomerId());
        assertEquals("Nguyen Van A", command.getCustomerName());
        assertEquals(1, command.getItems().size());
        assertEquals("I001", command.getItems().get(0).getItemId());
        assertEquals(0, Double.valueOf(1000).compareTo(command.getItems().get(0).getPrice()));
    }

    @Test
    @DisplayName("Should map PlaceOrderResult to PlaceOrderResponse")
    void shouldMapResultToResponse() {
        PlaceOrderResult result = PlaceOrderResult.builder()
                .orderId("O001")
                .customerId("C001")
                .totalAmount(Double.valueOf(2050))
                .message("Order placed successfully")
                .build();

        PlaceOrderResponse response = mapper.toResponse(result);

        assertNotNull(response);
        assertEquals("O001", response.getOrderId());
        assertEquals("C001", response.getCustomerId());
        assertEquals(0, Double.valueOf(2050).compareTo(response.getTotalAmount()));
        assertEquals("Order placed successfully", response.getMessage());
    }
}