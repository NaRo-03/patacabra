package com.patacabra.model;

import jakarta.persistence.*;

/*
  Línea de venta: un accesorio incluido en una venta (tabla TLineasVenta).
  Resuelve la relación N:M entre Sale y Accessory.
 */
@Entity
@Table(name = "TLineasVenta")
public class SaleLine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Cantidad", nullable = false)
    private int cantidad;

    @Column(name = "PrecioUnitario", nullable = false)
    private double precioUnitario;

    // N:1 con Sale -> columna idVenta (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idVenta", nullable = false)
    private Sale venta;

    // N:1 con Accessory -> columna idAccesorio (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idAccesorio", nullable = false)
    private Accessory accesorio;

    public SaleLine() {
    }

    public SaleLine(int cantidad, double precioUnitario, Accessory accesorio) {
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
        this.accesorio = accesorio;
    }

    /*
      Importe de la línea: cantidad x precio unitario.
     */
    public double getSubtotal() {
        return cantidad * precioUnitario;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public Sale getVenta() {
        return venta;
    }

    public void setVenta(Sale venta) {
        this.venta = venta;
    }

    public Accessory getAccesorio() {
        return accesorio;
    }

    public void setAccesorio(Accessory accesorio) {
        this.accesorio = accesorio;
    }

    @Override
    public String toString() {
        return "SaleLine{id=" + id + ", accesorio=" + (accesorio != null ? accesorio.getNombre() : "null")
                + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + "}";
    }
}
