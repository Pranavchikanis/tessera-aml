package com.tessera.dto;

import java.math.BigDecimal;
import java.sql.Date;

public interface VelocityAggregationDTO {
    Date getTxDate();
    BigDecimal getTotalAmount();
}
