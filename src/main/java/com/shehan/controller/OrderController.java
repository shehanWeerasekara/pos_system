package com.shehan.controller;

import com.shehan.domain.OrderStatus;
import com.shehan.domain.PaymentType;
import com.shehan.payload.dto.OrderDto;
import com.shehan.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderDto> createOrder(
            @RequestBody
            OrderDto order
    ) throws Exception {
        return ResponseEntity.ok(orderService.createOrder(order));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderDto> getOrderById(
            @PathVariable
            Long id
    ) throws Exception {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/branch/{branchId}")
    public ResponseEntity<List<OrderDto>> getOrderByBranch(
            @PathVariable
            Long branchId,
            @RequestParam(required = false)
            Long customerId,
            @RequestParam(required = false)
            Long cashierId,
            @RequestParam(required = false)
            PaymentType paymentType,
            @RequestParam(required = false)
            OrderStatus orderStatus
    ) {
        return ResponseEntity.ok(orderService.getOrdersByBranch(
                branchId, customerId, cashierId, paymentType, orderStatus
        ));
    }

    @GetMapping("/cashier/{id}")
    public ResponseEntity<List<OrderDto>> getOrderByCashier(
            @PathVariable
            Long id
    ) {
        return ResponseEntity.ok(orderService.getOrderByCashier(id));
    }

    @GetMapping("/today/branch/{id}")
    public ResponseEntity<List<OrderDto>> getTodayOrders(
            @PathVariable
            Long id
    ) {
        return ResponseEntity.ok(orderService.getTodayOrdersByBranch(id));
    }

    @GetMapping("/customer/{id}")
    public ResponseEntity<List<OrderDto>> getCustomerOrder(
            @PathVariable
            Long id
    ) {
        return ResponseEntity.ok(orderService.getOrdersByCustomerId(id));
    }

    @GetMapping("/recent/{branchId}")
    public ResponseEntity<List<OrderDto>> getRecentOrder(
            @PathVariable
            Long branchId
    ) {
        return ResponseEntity.ok(orderService.getTop5RecentOrdersByBranchId(branchId));
    }
}