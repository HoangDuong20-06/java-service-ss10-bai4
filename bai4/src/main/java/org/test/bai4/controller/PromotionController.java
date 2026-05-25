package org.test.bai4.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.test.bai4.dto.OrderRequest;
import org.test.bai4.dto.PromotionRequest;
import org.test.bai4.modal.Order;
import org.test.bai4.modal.Promotion;
import org.test.bai4.service.PromotionService;

@RestController
@RequestMapping("/api/promo")
public class PromotionController {

    private final PromotionService promotionService;

    public PromotionController(PromotionService promotionService) {
        this.promotionService = promotionService;
    }
    @PostMapping
    public ResponseEntity<Promotion> createPromo(@Valid @RequestBody PromotionRequest request) {
        return ResponseEntity.ok(promotionService.createPromotion(request));
    }

    @PostMapping("/apply")
    public ResponseEntity<Order> applyPromo(@Valid @RequestBody OrderRequest request) {
        Order updatedOrder = promotionService.applyPromotion(request.getOrderId(), request.getPromoCode());
        return ResponseEntity.ok(updatedOrder);
    }
}
