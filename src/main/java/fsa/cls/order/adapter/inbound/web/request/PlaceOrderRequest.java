package fsa.cls.order.adapter.inbound.web.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PlaceOrderRequest {

    @NotBlank(message = "customerId must not be blank")
    private String customerId;

    @NotBlank(message = "customerName must not be blank")
    private String customerName;

    @Valid
    @NotEmpty(message = "items must not be empty")
    private List<OrderItemsRequest> items;
}