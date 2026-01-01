package tech.pinhadev.loans.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.pinhadev.loans.controller.dto.CustomerLoanRequest;
import tech.pinhadev.loans.service.CustomerLoanService;

@RestController
public class LoanController {

    private final CustomerLoanService loanService;

    public LoanController(CustomerLoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping(value = "/customer-loans")
    public ResponseEntity<?> customerLoans(@RequestBody CustomerLoanRequest customerLoansRequest) {
        var response = loanService.checkLoanAvailability(customerLoansRequest);

        return ResponseEntity.ok(response);
    }
}
