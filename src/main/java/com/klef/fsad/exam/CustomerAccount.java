package com.klef.fsad.exam;

import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "customer_account")
public class CustomerAccount {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "name", nullable = false)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @Temporal(TemporalType.DATE)
    @Column(name = "account_date")
    private Date date;
    
    @Column(name = "status")
    private String status;
    
    @Column(name = "balance")
    private Double balance;

    // Default Constructor
    public CustomerAccount() {
    }

    // Parameterized Constructor
    public CustomerAccount(String name, String description, Date date, String status, Double balance) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.status = status;
        this.balance = balance;
    }

    // Getters and Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getDate() {
        return date;
    }

    public void setDate(Date date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }
}
