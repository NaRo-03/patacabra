package com.patacabra.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/*
  An accessory for sale: helmets, gloves, luggage...
 */
@Entity
@Table(name = "TAccesorios")
public class Accessory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Nombre", nullable = false, length = 100)
    private String name;

    @Column(name = "Categoria", length = 50)
    private String category;

    @Column(name = "Precio", nullable = false)
    private double price;

    @Column(name = "Stock", nullable = false)
    private int stock;

    // 1:N with SaleLine. The foreign key lives in the sale lines table.
    @OneToMany(mappedBy = "accessory")
    private List<SaleLine> lines = new ArrayList<>();

    public Accessory() {
    }

    public Accessory(String name, String category, double price, int stock) {
        this.name = name;
        this.category = category;
        this.price = price;
        this.stock = stock;
    }

    /*
      Adds a sale line for this accessory and links the line back to it.
     */
    public void addLine(SaleLine line) {
        lines.add(line);
        line.setAccessory(this);
    }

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

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<SaleLine> getLines() {
        return lines;
    }

    public void setLines(List<SaleLine> lines) {
        this.lines = lines;
    }

    @Override
    public String toString() {
        return "Accessory{id=" + id + ", name='" + name + "', category='" + category
                + "', price=" + price + ", stock=" + stock + "}";
    }
}
