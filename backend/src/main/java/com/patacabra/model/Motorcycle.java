package com.patacabra.model;

import jakarta.persistence.*;

/*
  A motorcycle unit in the dealership.
 */
@Entity
@Table(name = "TMotos")
public class Motorcycle {

    public enum MotorcycleType {
        NAKED, TRAIL, SCOOTER, SPORT, CUSTOM, OTHER
    }

    public enum Condition {
        NEW, USED
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Bastidor", nullable = false, unique = true, length = 17)
    private String vin;

    @Column(name = "Marca", nullable = false, length = 50)
    private String brand;

    @Column(name = "Modelo", nullable = false, length = 50)
    private String model;

    @Column(name = "Cilindrada")
    private int displacement;

    @Enumerated(EnumType.STRING)
    @Column(name = "Tipo", length = 20)
    private MotorcycleType type;

    @Column(name = "Color", length = 30)
    private String color;

    @Column(name = "Anio")
    private int manufactureYear;

    @Column(name = "Km")
    private int mileage;

    @Enumerated(EnumType.STRING)
    @Column(name = "Estado", nullable = false, length = 15)
    private Condition condition;

    @Column(name = "Precio", nullable = false)
    private double price;

    @Column(name = "Disponible", nullable = false)
    private boolean available;

    // 1:1 with Sale. The foreign key lives in the sales table, so this side uses mappedBy.
    @OneToOne(mappedBy = "motorcycle")
    private Sale sale; // null while the motorcycle is still in stock

    public Motorcycle() {
        this.available = true;
    }

    public Motorcycle(String vin, String brand, String model, int displacement, MotorcycleType type,
                      String color, int manufactureYear, int mileage, Condition condition, double price,
                      boolean available) {
        this.vin = vin;
        this.brand = brand;
        this.model = model;
        this.displacement = displacement;
        this.type = type;
        this.color = color;
        this.manufactureYear = manufactureYear;
        this.mileage = mileage;
        this.condition = condition;
        this.price = price;
        this.available = available;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getDisplacement() {
        return displacement;
    }

    public void setDisplacement(int displacement) {
        this.displacement = displacement;
    }

    public MotorcycleType getType() {
        return type;
    }

    public void setType(MotorcycleType type) {
        this.type = type;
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

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    @Override
    public String toString() {
        return "Motorcycle{id=" + id + ", vin='" + vin + "', brand='" + brand + "', model='" + model
                + "', displacement=" + displacement + ", type=" + type + ", color='" + color
                + "', manufactureYear=" + manufactureYear + ", mileage=" + mileage + ", condition=" + condition
                + ", price=" + price + ", available=" + available + "}";
    }
}
