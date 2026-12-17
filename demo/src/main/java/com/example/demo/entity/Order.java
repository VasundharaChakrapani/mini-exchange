package com.example.demo.entity;
import java.math.BigDecimal;
import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name = "orders")
public class Order {
    int quantity;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    long id;
    public enum Side {
        BUY,
        SELL
    }
    public enum Status {
        OPEN,
        FILLED,
        CANCELLED
    }
    @Enumerated(jakarta.persistence.EnumType.STRING)
    Side side;
    @Enumerated(jakarta.persistence.EnumType.STRING)
    Status status;
    String symbol;
    BigDecimal price;
    Instant timestamp;
}
