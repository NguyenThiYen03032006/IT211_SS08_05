package com.it211_ss08_05.aspect;

import java.time.LocalTime;

import com.it211_ss08_05.model.MarketClosedException;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(2)
public class TradingTimeAspect {

    @Before("execution(* ra.edu.ex5.service.PlaceOrderService.placeOrder(..))")
    public void checkTradingTime() {
        LocalTime now = LocalTime.now();
        LocalTime start = LocalTime.MIN;
        LocalTime end = LocalTime.MAX;

        if (now.isBefore(start) || now.isAfter(end)) {
            throw new MarketClosedException("Thị trường đang đóng cửa");
        }
    }
}

