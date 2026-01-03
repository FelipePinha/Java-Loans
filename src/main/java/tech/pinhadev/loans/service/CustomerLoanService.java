package tech.pinhadev.loans.service;

import org.springframework.stereotype.Service;
import tech.pinhadev.loans.controller.dto.CustomerLoanRequest;
import tech.pinhadev.loans.controller.dto.CustomerLoanResponse;
import tech.pinhadev.loans.controller.dto.LoansResponse;
import tech.pinhadev.loans.domain.Loan;
import tech.pinhadev.loans.domain.LoanType;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerLoanService {

    public CustomerLoanResponse checkLoanAvailability(CustomerLoanRequest request) {
        var customer = request.toCustomer();
        var loan = new Loan(customer);

        List<LoansResponse> loans = new ArrayList<>();

        if(loan.isPersonalLoanAvailable()) {
            loans.add(new LoansResponse(LoanType.PERSONAL, loan.getPersonalLoanInterestRate()));
        }

        if(loan.isConsignmentLoanAvailable()) {
            loans.add(new LoansResponse(LoanType.CONSIGNMENT, loan.getConsignmentLoanInterestRate()));
        }

        if(loan.isGuaranteedLoanAvailable()) {
            loans.add(new LoansResponse(LoanType.GUARANTEED, loan.getGuaranteedInterestRate()));
        }

        return new CustomerLoanResponse(request.name(), loans);
    }
}
