package com.stackly.ftps.service;

import java.math.BigDecimal;


public interface FraudService {
    void validateTransaction(BigDecimal amount);

}
