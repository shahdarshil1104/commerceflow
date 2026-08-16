package com.commerceflow.dto;
import com.commerceflow.model.OrderStatus;
import jakarta.validation.constraints.NotNull;
public record OrderStatusUpdateRequest(@NotNull OrderStatus status) {}
