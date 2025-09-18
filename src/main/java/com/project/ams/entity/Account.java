package com.project.ams.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "accounts")
public class Account {
    @Id
    private int accountNo;

    @Column(name = "Customer_Name")
    private String custName;

    @Column(name = "Balance")
    private double balance;
    @Column(name = "Type")
    private String type;
    @Column(name="Transaction_History")
    private List<String> transactionHistory = new ArrayList<>();
    private String message;
    @Column(name="FreeField1")
    private double rateOrLimit;

    public Account(int accountNo, String custName, double balance,String type,double rateOrLimit) {
        this.accountNo = accountNo;
        this.custName = custName;
        this.balance = balance;
        this.type = type;
        this.rateOrLimit=rateOrLimit;
    }


    public void addTransaction(String transaction) {
        this.transactionHistory.add(transaction);
    }

    public void deposit(double amount) { balance += amount; }
    public void withdraw(double amount) { balance -= amount; }
}
