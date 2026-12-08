package com.patacabra.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;

/*
  A catalog entry: one motorcycle model, shared by all its physical units.
 */
@Entity
@Table(name = "motorcycle_models",
        uniqueConstraints = @UniqueConstraint(columnNames = {"brand", "name"}))
public class MotorcycleModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String brand;

    @NotBlank @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String name;

    @Positive
    @Column(nullable = false)
    private int displacement;

    @Enumerated(EnumType.STRING)
    @Column(length = 20)
    private MotorcycleType type;

    @Positive
    @Column(precision = 10, scale = 2)
    private BigDecimal recommendedPrice;

    public MotorcycleModel() {
    }

    public MotorcycleModel(String brand, String name, int displacement, MotorcycleType type,
                           BigDecimal recommendedPrice) {
        this.brand = brand;
        this.name = name;
        this.displacement = displacement;
        this.type = type;
        this.recommendedPrice = recommendedPrice;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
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

    public BigDecimal getRecommendedPrice() {
        return recommendedPrice;
    }

    public void setRecommendedPrice(BigDecimal recommendedPrice) {
        this.recommendedPrice = recommendedPrice;
    }

    @Override
    public String toString() {
        return "MotorcycleModel{" +
                "id=" + id +
                ", brand='" + brand + '\'' +
                ", name='" + name + '\'' +
                ", displacement=" + displacement +
                ", type=" + type +
                ", recommendedPrice=" + recommendedPrice +
                '}';
    }
}
