package com.it211_ss08_05.service;

import com.it211_ss08_05.model.AccountBalance;
import com.it211_ss08_05.responsitory.AccountBalanceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AccountBalanceRepository accountBalanceRepository;

    @Override
    public void run(String... args) {
        accountBalanceRepository.findByUsername("sandz1")
                .orElseGet(() -> accountBalanceRepository.save(
                        new AccountBalance(null, "sandz1", 5_000_000.0)
                ));
    }
}


