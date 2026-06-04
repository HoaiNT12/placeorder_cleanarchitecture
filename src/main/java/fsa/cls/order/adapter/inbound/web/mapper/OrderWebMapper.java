package fsa.cls.order.adapter.inbound.web.mapper;

import fsa.cls.order.adapter.inbound.web.request.PlaceOrderRequest;
import fsa.cls.order.adapter.inbound.web.response.PlaceOrderResponse;
import fsa.cls.order.application.order.dto.PlaceOrderCommand;
import fsa.cls.order.application.order.dto.PlaceOrderResult;
import org.springframework.stereotype.Component;

@Component
public class OrderWebMapper {

    public PlaceOrderCommand toCommand(PlaceOrderRequest request) {
        return PlaceOrderCommand.builder()
                .customerId(request.getCustomerId())
                .customerName(request.getCustomerName())
                .items(request.getItems().stream()
                        .map(item -> PlaceOrderCommand.OrderItemCommand.builder()
                                .itemId(item.getItemId())
                                .itemName(item.getItemName())
                                .price(item.getPrice())
                                .quantity(item.getQuantity())
                                .build())
                        .toList())
                .build();
    }

    public PlaceOrderResponse toResponse(PlaceOrderResult result) {
        return PlaceOrderResponse.builder()
                .orderId(result.getOrderId())
                .customerId(result.getCustomerId())
                .totalAmount(result.getTotalAmount())
                .message(result.getMessage())
                .build();
    }
}