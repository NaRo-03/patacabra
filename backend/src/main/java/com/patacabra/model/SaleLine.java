package com.patacabra.model;

import jakarta.persistence.*;

/*
  A sale line: one accessory included in a sale.
  Resolves the N:M relationship between Sale and Accessory.
 */
@Entity
@Table(name = "TLineasVenta")
public class SaleLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Cantidad", nullable = false)
    private int quantity;

    @Column(name = "PrecioUnitario", nullable = false)
    private double unitPrice;

    // N:1 with Sale (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idVenta", nullable = false)
    private Sale sale;

    // N:1 with Accessory (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idAccesorio", nullable = false)
    private Accessory accessory;

    public SaleLine() {
    }

    public SaleLine(int quantity, double unitPrice, Accessory accessory) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.accessory = accessory;
    }

    /*
      Line amount: quantity x unit price.
     */
    public double getSubtotal() {
        return quantity * unitPrice;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(double unitPrice) {
        this.unitPrice = unitPrice;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    public Accessory getAccessory() {
        return accessory;
    }

    public void setAccessory(Accessory accessory) {
        this.accessory = accessory;
    }

    @Override
    public String toString() {
        return "SaleLine{id=" + id + ", accessory=" + (accessory != null ? accessory.getName() : "null")
                + ", quantity=" + quantity + ", unitPrice=" + unitPrice + "}";
    }
}
