package com.it211_ss08_05.responsitory;

import com.it211_ss08_05.model.StockOrder;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StockOrderRepository extends JpaRepository<StockOrder, Long> {
}
