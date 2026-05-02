package com.klef.fsad.exam.delivery;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="delivery_table")
public class Delivery 
{
    @Id
    private int id;

    @Column(length = 100, nullable = false)
    private String name;

    @Column(nullable = false)
    private String date;

    @Column(length = 50, nullable = false)
    private String status;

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

    // toString()

    @Override
    public String toString() {
        return "Delivery [id=" + id + ", name=" + name + ", date=" + date + ", status=" + status + "]";
    }
}