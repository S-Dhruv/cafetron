package com.cafetron.order.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

public record PlaceOrderRequest(
        @NotBlank String pickupSlot,
        @NotBlank String pickupSlotTime,
        @NotBlank String location,
        @NotBlank String pickupTimeZone,
        @Valid @NotEmpty List<PlaceOrderItemRequest> items
) {
}
