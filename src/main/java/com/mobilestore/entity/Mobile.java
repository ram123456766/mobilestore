package com.mobilestore.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "mobiles")
public class Mobile {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;       // ADD THIS
    private double price;
    private int stock;          // ADD THIS
    private String description;

    public Mobile() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }

    public String getModel() { return model; }  // ADD GETTER
    public void setModel(String model) { this.model = model; } // ADD SETTER

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public int getStock() { return stock; } // ADD GETTER
    public void setStock(int stock) { this.stock = stock; } // ADD SETTER

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
