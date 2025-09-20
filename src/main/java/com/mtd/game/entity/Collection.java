package com.mtd.game.entity;

import java.time.LocalDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

// 1. Replaced @Entity with @Document to mark this as a MongoDB document
@Document(collection = "collections")
public class Collection {

    // 2. Changed ID type from int to String, the standard for MongoDB
    @Id
    private String id;
    private float amount;
    private LocalDate date;
    
    public Collection() {}
    public Collection(float amount, LocalDate date) {
        super();
        this.amount = amount;
        this.date = date;
    }
    
    // 3. Updated getter and setter for the String ID
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public float getAmount() {
        return amount;
    }
    public void setAmount(float amount) {
        this.amount = amount;
    }
    public LocalDate getDate() {
        return date;
    }
    public void setDate(LocalDate date) {
        this.date = date;
    }
}