package fsa.cls.order.application.order.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderResult {
    private String orderId;
    private String customerId;
    private Double totalAmount;
    private String message;
}