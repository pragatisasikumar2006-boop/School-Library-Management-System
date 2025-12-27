package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;

@Entity
public class Fine {
    @Id
    @GeneratedValue
    private long fineId;
    private double amount;
    @OneToOne
    @JoinColumn(name="borrow_id")
    private Borrow borrow;
    public long getFineId() {
        return fineId;
    }
    public void setFineId(long fineId) {
        this.fineId = fineId;
    }
    public double getAmount() {
        return amount;
    }
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public Fine(double amount) {
        this.amount = amount;
        
    }
    public Fine() {
    }

}