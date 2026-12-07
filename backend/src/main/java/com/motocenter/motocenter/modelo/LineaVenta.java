package com.motocenter.motocenter.modelo;

import jakarta.persistence.*;

/*
  Línea de venta: un accesorio incluido en una venta (tabla TLineasVenta).
  Resuelve la relación N:M entre Venta y Accesorio.
 */
@Entity
@Table(name = "TLineasVenta")
public class LineaVenta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Cantidad", nullable = false)
    private int cantidad;

    @Column(name = "PrecioUnitario", nullable = false)
    private double precioUnitario;

    // N:1 con Venta -> columna idVenta (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idVenta", nullable = false)
    private Venta venta;

    // N:1 con Accesorio -> columna idAccesorio (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idAccesorio", nullable = false)
    private Accesorio accesorio;

    public LineaVenta() {
    }

    public LineaVenta(int cantidad, double precioUnitario, Accesorio accesorio) {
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

    public Venta getVenta() {
        return venta;
    }

    public void setVenta(Venta venta) {
        this.venta = venta;
    }

    public Accesorio getAccesorio() {
        return accesorio;
    }

    public void setAccesorio(Accesorio accesorio) {
        this.accesorio = accesorio;
    }

    @Override
    public String toString() {
        return "LineaVenta{id=" + id + ", accesorio=" + (accesorio != null ? accesorio.getNombre() : "null")
                + ", cantidad=" + cantidad + ", precioUnitario=" + precioUnitario + "}";
    }
}
