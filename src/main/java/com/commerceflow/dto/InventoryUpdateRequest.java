package com.commerceflow.dto;
import jakarta.validation.constraints.PositiveOrZero;
public record InventoryUpdateRequest(@PositiveOrZero int quantity) {}
