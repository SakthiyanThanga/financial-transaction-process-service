package com.stackly.ftps.serviceimpl;


import com.stackly.ftps.entity.FraudRule;
import com.stackly.ftps.exception.FraudDetectedException;
import com.stackly.ftps.repository.FraudRuleRepository;
import com.stackly.ftps.service.FraudService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class FraudServiceImpl implements FraudService {

    private final FraudRuleRepository fraudRuleRepository;

    @Override
    public void validateTransaction(
            BigDecimal amount) {

        List<FraudRule> rules =
                fraudRuleRepository.findAll();

        for (FraudRule rule : rules) {

            if (rule.isEnabled() &&
                    amount.compareTo(
                            rule.getMaxAmountLimit()) > 0) {

                throw new FraudDetectedException(
                        "Fraud rule triggered: "
                                + rule.getRuleName());
            }
        }
    }
}
