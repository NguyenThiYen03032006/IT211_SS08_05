package com.it211_ss08_05.responsitory;
import java.util.Optional;

import com.it211_ss08_05.model.AccountBalance;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountBalanceRepository extends JpaRepository<AccountBalance, Long> {

    Optional<AccountBalance> findByUsername(String username);
}
