package com.parkinggarage.model;

import java.time.LocalDateTime;

public class Payment {
    private double amount;
    private boolean isPaid;
    private LocalDateTime paymentTime;

    public Payment(double amount) {
        this.amount = amount;
        this.isPaid = false;
    }

    public void processPayment() {
        this.isPaid = true;
        this.setPaymentTime(LocalDateTime.now());
    }

    public boolean isPaid() { return isPaid; }
    public double getAmount() { return amount; }

	public LocalDateTime getPaymentTime() {
		return paymentTime;
	}

	public void setPaymentTime(LocalDateTime paymentTime) {
		this.paymentTime = paymentTime;
	}
}