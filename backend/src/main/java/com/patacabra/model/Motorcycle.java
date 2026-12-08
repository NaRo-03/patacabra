package com.patacabra.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

/*
  A physical motorcycle unit, identified by its VIN.
  Brand, name, displacement and type belong to its MotorcycleModel.
 */
@Entity
@Table(name = "motorcycles")
public class Motorcycle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 17)
    private String vin;

    // N:1 with MotorcycleModel (NOT NULL). Unidirectional: the catalog does not list its units.
    @ManyToOne(optional = false)
    @JoinColumn(name = "model_id", nullable = false)
    private MotorcycleModel model;

    @Column(length = 30)
    private String color;

    private int manufactureYear;

    private int mileage;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private Condition condition;

    // Asking price for this unit (may differ from the model's recommended price)
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    @Column(nullable = false)
    private boolean available;

    // N:1 with Customer (optional): empty while the motorcycle is for sale
    @ManyToOne
    @JoinColumn(name = "owner_id")
    private Customer owner;

    // 1:1 with Sale. The foreign key lives in the sales table, so this side uses mappedBy.
    @OneToOne(mappedBy = "motorcycle")
    private Sale sale; // null while the motorcycle is still in stock

    public Motorcycle() {
        this.available = true;
    }

    public Motorcycle(String vin, MotorcycleModel model, String color, int manufactureYear, int mileage,
                      Condition condition, BigDecimal price, boolean available) {
        this.vin = vin;
        this.model = model;
        this.color = color;
        this.manufactureYear = manufactureYear;
        this.mileage = mileage;
        this.condition = condition;
        this.price = price;
        this.available = available;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public MotorcycleModel getModel() {
        return model;
    }

    public void setModel(MotorcycleModel model) {
        this.model = model;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getManufactureYear() {
        return manufactureYear;
    }

    public void setManufactureYear(int manufactureYear) {
        this.manufactureYear = manufactureYear;
    }

    public int getMileage() {
        return mileage;
    }

    public void setMileage(int mileage) {
        this.mileage = mileage;
    }

    public Condition getCondition() {
        return condition;
    }

    public void setCondition(Condition condition) {
        this.condition = condition;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        this.owner = owner;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    @Override
    public String toString() {
        return "Motorcycle{id=" + id + ", vin='" + vin + "'"
                + ", model=" + (model != null ? model.getBrand() + " " + model.getName() : "null")
                + ", color='" + color + "', manufactureYear=" + manufactureYear + ", mileage=" + mileage
                + ", condition=" + condition + ", price=" + price + ", available=" + available
                + ", owner=" + (owner != null ? owner.getDni() : "null") + "}";
    }
}
