package fsa.cls.order.domain.order.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderItems {
    private Item item;
    private Integer quantity;

    public Double getSubTotal() {
        if (item == null || item.getPrice() == null || quantity == null) {
            return 0.0;
        }
        return item.getPrice() * quantity;
    }
}