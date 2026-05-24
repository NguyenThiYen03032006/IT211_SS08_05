package com.it211_ss08_05.controller;

import com.it211_ss08_05.model.OrderRequest;
import com.it211_ss08_05.model.StockOrder;
import com.it211_ss08_05.service.PlaceOrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final PlaceOrderService placeOrderService;

    @PostMapping("/place")
    public ResponseEntity<StockOrder> placeOrder(@Valid @RequestBody OrderRequest request,
                                                 @RequestHeader("X-User") String username) {
        return ResponseEntity.ok(placeOrderService.placeOrder(request, username));
    }
}
