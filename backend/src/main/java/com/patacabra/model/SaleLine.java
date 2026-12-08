package com.patacabra.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/*
  A sale line: one accessory included in a sale.
  Resolves the N:M relationship between Sale and Accessory.
 */
@Entity
@Table(name = "sale_lines")
public class SaleLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Positive
    @Column(nullable = false)
    private int quantity;

    @NotNull @PositiveOrZero
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal unitPrice;

    // N:1 with Sale (NOT NULL)
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "sale_id", nullable = false)
    private Sale sale;

    // N:1 with Accessory (NOT NULL)
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "accessory_id", nullable = false)
    private Accessory accessory;

    public SaleLine() {
    }

    public SaleLine(int quantity, BigDecimal unitPrice, Accessory accessory) {
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.accessory = accessory;
    }

    /*
      Line amount: quantity x unit price.
     */
    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }

    public void setUnitPrice(BigDecimal unitPrice) {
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
