package tech.pinhadev.loans.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import tech.pinhadev.loans.controller.dto.CustomerLoanRequest;

@RestController
public class LoanController {

    @PostMapping(value = "/customer-loans")
    public ResponseEntity<?> customerLoans(@RequestBody CustomerLoanRequest customerLoansRequest) {

        return ResponseEntity.ok().build();
    }
}
