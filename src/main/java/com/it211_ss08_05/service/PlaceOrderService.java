package com.it211_ss08_05.service;

import com.it211_ss08_05.model.MarginViolationException;
import com.it211_ss08_05.model.OrderRequest;
import com.it211_ss08_05.model.StockOrder;
import com.it211_ss08_05.responsitory.StockOrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PlaceOrderService {

    private static final double REFERENCE_PRICE = 100.0;
    private static final double MAX_DEVIATION = 0.07;

    private final StockOrderRepository stockOrderRepository;

    public StockOrder placeOrder(OrderRequest req, String username) {
        double lowerBound = REFERENCE_PRICE * (1 - MAX_DEVIATION);
        double upperBound = REFERENCE_PRICE * (1 + MAX_DEVIATION);

        if (req.getPrice() < lowerBound || req.getPrice() > upperBound) {
            throw new MarginViolationException("Giá đặt lệnh lệch quá 7% so với giá tham chiếu 100.0");
        }

        StockOrder order = new StockOrder();
        order.setStockCode(req.getStockCode());
        order.setQuantity(req.getQuantity());
        order.setPrice(req.getPrice());
        order.setOrderType(req.getOrderType());

        return stockOrderRepository.save(order);
    }
}
