package tech.pinhadev.loans.domain;

public class Loan {
    private final Customer customer;

    public Loan(Customer customer) {
        this.customer = customer;
    }

    public boolean isPersonalLoanAvailable() {
        return basicLoan();
    }

    public boolean isConsignmentLoanAvailable() {
        return customer.isEqualOrHigherThan(5000.0);
    }
    
    public boolean isGuaranteedLoanAvailable() {
        return basicLoan();
    }

    private boolean basicLoan() {
        if(customer.isEqualOrLowerThan(3000.0)) {
            return true;
        }

        return customer.isBetween(3000.0, 5000.0)
                && customer.isCustomerAgeBelow(30)
                && customer.isFromLocation("sp");
    }

    public double getPersonalLoanInterestRate() {
        if(isPersonalLoanAvailable()) {
            return 4.0;
        }

        throw new LoanNotAvailableException();
    }

    public double getConsignmentLoanInterestRate() {
        if(isConsignmentLoanAvailable()) {
            return 2.0;
        }

        throw new LoanNotAvailableException();
    }

    public double getGuaranteedInterestRate() {
        if(isPersonalLoanAvailable()) {
            return 3.0;
        }

        throw new LoanNotAvailableException();
    }
}
