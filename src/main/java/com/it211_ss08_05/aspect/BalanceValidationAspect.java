package com.it211_ss08_05.aspect;

import com.it211_ss08_05.model.AccountBalance;
import com.it211_ss08_05.model.InsufficientFundsException;
import com.it211_ss08_05.model.OrderRequest;
import com.it211_ss08_05.responsitory.AccountBalanceRepository;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Aspect
@Component
@Order(3)
public class BalanceValidationAspect {

    private final AccountBalanceRepository accountBalanceRepository;

    public BalanceValidationAspect(AccountBalanceRepository accountBalanceRepository) {
        this.accountBalanceRepository = accountBalanceRepository;
    }

    @Before("execution(* ra.edu.ex5.service.PlaceOrderService.placeOrder(..))")
    public void checkBalance(JoinPoint joinPoint) {
        String username = resolveUsername(joinPoint);
        OrderRequest request = (OrderRequest) joinPoint.getArgs()[0];
        double requiredCash = request.getQuantity() * request.getPrice();

        AccountBalance accountBalance = accountBalanceRepository.findByUsername(username)
                .orElseThrow(() -> new InsufficientFundsException("Không tìm thấy tài khoản của user: " + username));

        if (accountBalance.getCashAvailable() < requiredCash) {
            throw new InsufficientFundsException("Số dư không đủ để đặt lệnh");
        }
    }

    private String resolveUsername(JoinPoint joinPoint) {
        ServletRequestAttributes attributes = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attributes != null) {
            HttpServletRequest request = attributes.getRequest();
            String username = request.getHeader("X-User");
            if (username != null && !username.isBlank()) {
                return username;
            }
        }

        Object[] args = joinPoint.getArgs();
        if (args.length > 1 && args[1] instanceof String) {
            return (String) args[1];
        }

        throw new InsufficientFundsException("Thiếu thông tin user X-User");
    }
}
