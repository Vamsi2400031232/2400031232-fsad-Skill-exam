package com.klef.fsad.exam;

import javax.persistence.*;

@Entity
@Table(name = "booking_table")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "customer_name", length = 50, nullable = false)
    private String name;

    @Column(name = "booking_date", nullable = false)
    private String date;

    @Column(name = "status", length = 20, nullable = false)
    private String status;

    // Default Constructor
    public Booking() {}

    // Parameterized Constructor
    public Booking(String name, String date, String status) {
        this.name = name;
        this.date = date;
        this.status = status;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Booking [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
    }
}
