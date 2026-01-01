package tech.pinhadev.loans.controller.dto;

import java.util.List;

public record CustomerLoanResponse(
        String customer,
        List<LoansResponse> loans
) {
}
