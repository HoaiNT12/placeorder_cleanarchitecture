package fsa.cls.order.adapter.inbound.web.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItemsRequest {

    @NotBlank(message = "itemId must not be blank")
    private String itemId;

    @NotBlank(message = "itemName must not be blank")
    private String itemName;

    @NotNull(message = "price must not be null")
    @Min(value = 0, message = "price must be greater than or equal to 0")
    private Double price;

    @NotNull(message = "quantity must not be null")
    @Min(value = 1, message = "quantity must be greater than 0")
    private Integer quantity;
}