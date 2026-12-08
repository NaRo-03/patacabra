package com.patacabra.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*
  The sale of one motorcycle to a customer, with optional accessories.
 */
@Entity
@Table(name = "sales")
public class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull @PastOrPresent
    @Column(nullable = false)
    private LocalDate saleDate;

    @NotNull @PositiveOrZero
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal finalPrice;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 15)
    private PaymentMethod paymentMethod;

    // N:1 with Customer (NOT NULL)
    @NotNull
    @ManyToOne(optional = false)
    @JoinColumn(name = "customer_id", nullable = false)
    private Customer customer;

    // 1:1 with Motorcycle (NOT NULL and UNIQUE: a motorcycle can only be sold once)

    @NotNull
    @OneToOne(optional = false)
    @JoinColumn(name = "motorcycle_id", nullable = false, unique = true)
    private Motorcycle motorcycle;

    // 1:N with SaleLine. Lines are saved and deleted together with the sale.
    @OneToMany(mappedBy = "sale", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SaleLine> lines = new ArrayList<>();

    public Sale() {
    }

    public Sale(LocalDate saleDate, BigDecimal finalPrice, PaymentMethod paymentMethod, Customer customer,
                Motorcycle motorcycle) {
        this.saleDate = saleDate;
        this.finalPrice = finalPrice;
        this.paymentMethod = paymentMethod;
        this.customer = customer;
        this.motorcycle = motorcycle;
    }

    /*
      Adds a line (accessory) to the sale and links the line back to the sale.
     */
    public void addLine(SaleLine line) {
        lines.add(line);
        line.setSale(this);
    }

    /*
      Sum of the accessory lines.
     */
    public BigDecimal getAccessoriesTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (SaleLine line : lines) {
            total = total.add(line.getSubtotal());
        }
        return total;
    }

    /*
      Sale total: motorcycle final price + accessories.
     */
    public BigDecimal getTotal() {
        return finalPrice.add(getAccessoriesTotal());
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getSaleDate() {
        return saleDate;
    }

    public void setSaleDate(LocalDate saleDate) {
        this.saleDate = saleDate;
    }

    public BigDecimal getFinalPrice() {
        return finalPrice;
    }

    public void setFinalPrice(BigDecimal finalPrice) {
        this.finalPrice = finalPrice;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Motorcycle getMotorcycle() {
        return motorcycle;
    }

    public void setMotorcycle(Motorcycle motorcycle) {
        this.motorcycle = motorcycle;
    }

    public List<SaleLine> getLines() {
        return lines;
    }

    public void setLines(List<SaleLine> lines) {
        this.lines = lines;
    }

    @Override
    public String toString() {
        return "Sale{id=" + id + ", saleDate=" + saleDate
                + ", customer=" + (customer != null ? customer.getFirstName() + " " + customer.getLastName() : "null")
                + ", motorcycle=" + (motorcycle != null ? motorcycle.getVin() : "null")
                + ", finalPrice=" + finalPrice + ", paymentMethod=" + paymentMethod + "}";
    }
}
