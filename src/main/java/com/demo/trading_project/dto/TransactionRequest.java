package com.demo.trading_project.dto;

import java.math.BigDecimal;

public record TransactionRequest(Long accountId, BigDecimal amount) {
}
