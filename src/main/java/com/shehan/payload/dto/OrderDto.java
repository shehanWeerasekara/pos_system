package com.shehan.payload.dto;

import com.shehan.model.Customer;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderDto {

    private Long id;

    private LocalDateTime createdAt;

    private Long branchId;
    private Long customerId;

    private BranchDto branch;

    private UserDto cashier;

    private Customer customer;

    private List<OrderItemDto> items;
}
