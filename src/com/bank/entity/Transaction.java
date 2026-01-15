package com.bank.entity;

import java.time.LocalDate;

public class Transaction {
    private LocalDate transactionDate;
    private String transactionUserName; // transaction made to
    private Double transactionAmount;
    private String transactionType;
    private Double initialBalance;
    private Double finalBalance;
    private String transactionPerformedBy; // loggedInUser

    public Transaction(String transactionType, Double transactionAmount, String transactionUserName, LocalDate transactionDate, Double initialBalance, Double finalBalance, String transacationPerformedBy) {
        this.transactionType = transactionType;
        this.transactionAmount = transactionAmount;
        this.transactionUserName = transactionUserName;
        this.transactionDate = transactionDate;
        this.initialBalance = initialBalance;
        this.finalBalance = finalBalance;
        this.transactionPerformedBy = transacationPerformedBy;
    }

    public Double getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(Double transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getTransactionUserName() {
        return transactionUserName;
    }

    public void setTransactionUserName(String transactionUserName) {
        this.transactionUserName = transactionUserName;
    }

    public LocalDate getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(LocalDate transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Double getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(Double initialBalance) {
        this.initialBalance = initialBalance;
    }

    public Double getFinalBalance() {
        return finalBalance;
    }

    public void setFinalBalance(Double finalBalance) {
        this.finalBalance = finalBalance;
    }

    public String getTransactionPerformedBy(){
        return transactionPerformedBy;
    }


    public void setTransactionPerformedBy(String transactionPerformedBy){
        this.transactionPerformedBy = transactionPerformedBy;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "transactionDate=" + transactionDate +
                ", transactionUserName='" + transactionUserName + '\'' +
                ", transactionAmount=" + transactionAmount +
                ", transactionType='" + transactionType + '\'' +
                ", initialBalance=" + initialBalance +
                ", finalBalance=" + finalBalance +
                ", transactionPerformedBy='" + transactionPerformedBy + '\'' +
                '}';
    }

}
