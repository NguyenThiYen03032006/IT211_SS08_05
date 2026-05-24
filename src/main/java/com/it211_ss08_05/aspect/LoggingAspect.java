package com.it211_ss08_05.aspect;

import com.it211_ss08_05.model.OrderRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Order(1)
public class LoggingAspect {

    @Before("execution(* ra.edu.ex5.service.PlaceOrderService.placeOrder(..))")
    public void logOrderInfo(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        OrderRequest request = (OrderRequest) args[0];
        String username = (String) args[1];

        System.out.println("[LOG] User=" + username
                + ", Stock=" + request.getStockCode()
                + ", Qty=" + request.getQuantity()
                + ", Price=" + request.getPrice()
                + ", Type=" + request.getOrderType());
    }
}
