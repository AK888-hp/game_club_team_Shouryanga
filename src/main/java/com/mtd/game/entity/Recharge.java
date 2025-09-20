package com.mtd.game.entity;

import java.time.LocalDateTime;


public class Recharge {
    private LocalDateTime dateTime = LocalDateTime.now();
    private float amount;
    public LocalDateTime getDateTime() {
        return dateTime;
    }
    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
    public float getAmount() {
        return amount;
    }
    public void setAmount(float amount) {
        this.amount = amount;
    }
}
