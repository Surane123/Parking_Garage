package com.parkinggarage.model;

import java.time.Duration;
import java.time.LocalDateTime;

public class ExitGate {
    private Tariff tariff;

    public ExitGate() {
        this.tariff = new Tariff();
    }

    public Payment calculatePayment(Ticket ticket) {
        Duration parkingDuration = Duration.between(ticket.getEntryTime(), LocalDateTime.now());
        double fee = tariff.calculateFee(ticket.getVehicle().getVehicleType(), parkingDuration);
        return new Payment(fee);
    }

    public boolean processExit(Ticket ticket, Payment payment) {
        if (payment.isPaid()) {
            ticket.getSpot().removeVehicle();
            return true;
        }
        return false;
    }
}