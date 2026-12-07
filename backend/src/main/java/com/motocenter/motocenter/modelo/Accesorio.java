package com.motocenter.motocenter.modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/*
  Accesorio a la venta: casco, guantes, maletas... (tabla TAccesorios).
 */
@Entity
@Table(name = "TAccesorios")
public class Accesorio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "Categoria", length = 50)
    private String categoria;

    @Column(name = "Precio", nullable = false)
    private double precio;

    @Column(name = "Stock", nullable = false)
    private int stock;

    // 1:N con LineaVenta. La clave ajena idAccesorio está en TLineasVenta.
    @OneToMany(mappedBy = "accesorio")
    private List<LineaVenta> lineas = new ArrayList<>();

    public Accesorio() {
    }

    public Accesorio(String nombre, String categoria, double precio, int stock) {
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    /*
      Añade una línea de venta de este accesorio y enlaza la línea con él.
     */
    public void addLinea(LineaVenta linea) {
        lineas.add(linea);
        linea.setAccesorio(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public List<LineaVenta> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaVenta> lineas) {
        this.lineas = lineas;
    }

    @Override
    public String toString() {
        return "Accesorio{id=" + id + ", nombre='" + nombre + "', categoria='" + categoria
                + "', precio=" + precio + ", stock=" + stock + "}";
    }
}
