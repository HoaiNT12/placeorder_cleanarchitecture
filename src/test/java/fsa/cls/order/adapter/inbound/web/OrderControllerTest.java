package fsa.cls.order.adapter.inbound.web;

import fsa.cls.order.adapter.inbound.web.mapper.OrderWebMapper;
import fsa.cls.order.adapter.inbound.web.request.PlaceOrderRequest;
import fsa.cls.order.adapter.inbound.web.response.PlaceOrderResponse;
import fsa.cls.order.application.order.dto.PlaceOrderCommand;
import fsa.cls.order.application.order.dto.PlaceOrderResult;
import fsa.cls.order.application.order.port.in.PlaceOrderUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

class OrderControllerTest {

    private PlaceOrderUseCase placeOrderUseCase;
    private OrderWebMapper orderWebMapper;
    private OrderController orderController;

    @BeforeEach
    void setUp() {
        placeOrderUseCase = mock(PlaceOrderUseCase.class);
        orderWebMapper = mock(OrderWebMapper.class);
        orderController = new OrderController(placeOrderUseCase, orderWebMapper);
    }

    @Test
    @DisplayName("placeOrder should map request, execute use case, and return mapped response")
    void placeOrder_shouldReturnMappedResponse() {
        PlaceOrderRequest request = new PlaceOrderRequest();
        PlaceOrderCommand command = mock(PlaceOrderCommand.class);
        PlaceOrderResult result = mock(PlaceOrderResult.class);
        PlaceOrderResponse expectedResponse = mock(PlaceOrderResponse.class);

        when(orderWebMapper.toCommand(request)).thenReturn(command);
        when(placeOrderUseCase.placeOrder(command)).thenReturn(result);
        when(orderWebMapper.toResponse(result)).thenReturn(expectedResponse);

        PlaceOrderResponse actualResponse = orderController.placeOrder(request);

        assertSame(expectedResponse, actualResponse);
        verify(orderWebMapper).toCommand(request);
        verify(placeOrderUseCase).placeOrder(command);
        verify(orderWebMapper).toResponse(result);
    }
}