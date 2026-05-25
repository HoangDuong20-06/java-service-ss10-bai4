package org.test.bai4.service;

import org.springframework.stereotype.Service;
import org.test.bai4.dto.PromotionRequest;
import org.test.bai4.exception.BusinessException;
import org.test.bai4.modal.Order;
import org.test.bai4.modal.Promotion;

import java.util.ArrayList;
import java.util.List;

@Service
public class PromotionService {

    private final List<Promotion> promotions = new ArrayList<>();
    private final List<Order> orders = new ArrayList<>();

    public PromotionService() {
        promotions.add(new Promotion(1L, "SUMMER50", 50, true));
        promotions.add(new Promotion(2L, "WINTER10", 10, false));


    }
    public Promotion createPromotion(PromotionRequest request) {
        Promotion promotion = new Promotion();
        promotion.setId((long) (promotions.size() + 1));
        promotion.setCode(request.getCode());
        promotion.setDiscountPercent(request.getDiscountPercent());
        promotion.setIsActive(request.getIsActive() != null ? request.getIsActive() : true);

        promotions.add(promotion);
        return promotion;
    }

    public Order applyPromotion(Long orderId, String promoCode) {
        if ("EXPIRED".equals(promoCode)) {
            throw new BusinessException("PROMO_INVALID", "Mã giảm giá đã hết hạn sử dụng");
        }
        if ("CRASH".equals(promoCode)) {
            throw new NullPointerException("Lỗi giả lập hệ thống bị crash!");
        }
        Order order = orders.stream()
                .filter(o -> o.getId().equals(orderId))
                .findFirst()
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Đơn hàng không tồn tại"));

        Promotion promotion = promotions.stream()
                .filter(p -> p.getCode().equalsIgnoreCase(promoCode))
                .findFirst()
                .orElseThrow(() -> new BusinessException("PROMO_INVALID", "Mã giảm giá không tồn tại"));

        if (!promotion.getIsActive()) {
            throw new BusinessException("PROMO_INVALID", "Mã giảm giá hiện tại không kích hoạt");
        }
        double discountAmount = order.getTotalAmount() * promotion.getDiscountPercent() / 100.0;
        double finalAmount = order.getTotalAmount() - discountAmount;

        order.setDiscountAmount(discountAmount);
        order.setFinalAmount(finalAmount);

        return order;
    }
}