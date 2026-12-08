package com.patacabra.model;

import com.patacabra.validation.ValidDni;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.util.ArrayList;
import java.util.List;

/*
  A customer of the dealership.
 */
@Entity
@Table(name = "customers")
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @ValidDni
    @Column(nullable = false, unique = true, length = 9)
    private String dni;

    @NotBlank @Size(max = 50)
    @Column(nullable = false, length = 50)
    private String firstName;

    @Size(max = 100)
    @Column(length = 100)
    private String lastName;

    @Email @Size(max = 100)
    @Column(length = 100)
    private String email;

    @Size(max = 15)
    @Column(length = 15)
    private String phone;

    @Size(max = 150)
    @Column(length = 150)
    private String address;

    // 1:N with Sale. The foreign key lives in the sales table.
    @OneToMany(mappedBy = "customer")
    private List<Sale> purchases = new ArrayList<>();

    public Customer() {
    }

    public Customer(String dni, String firstName, String lastName,
                    String email, String phone, String address) {
        this.dni = dni;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    /*
      Adds a purchase to the customer and links the sale back to the customer.
     */
    public void addPurchase(Sale sale) {
        purchases.add(sale);
        sale.setCustomer(this);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public List<Sale> getPurchases() {
        return purchases;
    }

    public void setPurchases(List<Sale> purchases) {
        this.purchases = purchases;
    }

    @Override
    public String toString() {
        return "Customer{id=" + id + ", dni='" + dni + "', firstName='" + firstName + "', lastName='" + lastName
                + "', email='" + email + "', phone='" + phone + "', address='" + address + "'}";
    }
}
