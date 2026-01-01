package tech.pinhadev.loans.domain;

public class Customer {
    private Integer age;
    private String cpf;
    private String name;
    private Double income;
    private String location;

    public Customer(Integer age, String cpf, String name, Double income, String location) {
        this.age = age;
        this.cpf = cpf;
        this.name = name;
        this.income = income;
        this.location = location;
    }

    public boolean isEqualOrLowerThan(double value) {
        return this.income <= value;
    }

    public boolean isBetween(double minValue, double maxValue) {
        return this.income > minValue && this.income < maxValue;
    }

    public boolean isCustomerAgeBelow(int age) {
        return this.age < age;
    }

    public boolean isFromLocation(String location) {
        return this.location.equalsIgnoreCase(location);
    }

    public boolean isEqualOrHigherThan(double value) {
        return this.income >= value;
    }
}
