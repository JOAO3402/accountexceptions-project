package model.entities;

import model.exceptions.DomainException;

public class Account {

    private Integer accountNumber;
    private String holderName;
    private Double balance;
    private Double withdrawLimit;

    public Account() {
    }

    public Account(Integer accountNumber, String holderName, Double balance, Double withdrawLimit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
        this.withdrawLimit = withdrawLimit;
    }

    public Integer getAccountNumber() {
        return accountNumber;
    }
    public void setAccountNumber(Integer accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }
    public void setHolderName(String holderName) {
        this.holderName = holderName;
    }

    public Double getBalance() {
        return balance;
    }

    public Double getWithdrawLimit() {
        return withdrawLimit;
    }
    public void setWithdrawLimit(Double withdrawLimit) {
        this.withdrawLimit = withdrawLimit;
    }

    public void deposit(Double amount) {
        balance += amount;
    }

    public void withdraw(Double amount) throws RuntimeException {
        if(amount > balance){
            throw new DomainException("Saldo insuficiente");
        }
        if(amount > withdrawLimit){
            throw new DomainException("O valor do saque excede o limite de saque");
        }
        balance -= amount;
    }

    public String toString(){
        StringBuilder sb = new StringBuilder();
        sb.append("Novo Saldo: " + String.format("%.2f", balance));
        return sb.toString();
    }
}
