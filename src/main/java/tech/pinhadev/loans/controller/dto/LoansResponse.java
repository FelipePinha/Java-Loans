package tech.pinhadev.loans.controller.dto;

import tech.pinhadev.loans.domain.LoanType;

public record LoansResponse(
        LoanType type,
        Integer interest_rate
) {
}
