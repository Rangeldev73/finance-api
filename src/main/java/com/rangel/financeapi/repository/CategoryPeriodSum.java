package com.rangel.financeapi.repository;

import java.math.BigDecimal;

public interface CategoryPeriodSum {
    Long getCategoryId();
    int getMonth();
    int getYear();
    BigDecimal getTotal();
}
