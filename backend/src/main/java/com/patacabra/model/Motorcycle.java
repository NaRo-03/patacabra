package com.patacabra.model;

import jakarta.persistence.*;

/*
  Unidad de moto en el concesionario (tabla TMotos).
 */
@Entity
@Table(name = "TMotos")
public class Motorcycle {

    public enum TipoMoto {
        NAKED, TRAIL, SCOOTER, DEPORTIVA, CUSTOM, OTRO
    }

    public enum Estado {
        NUEVA, SEGUNDA_MANO
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Bastidor", nullable = false, unique = true, length = 17)
    private String bastidor;

    @Column(name = "Marca", nullable = false, length = 50)
    private String marca;

    @Column(name = "Modelo", nullable = false, length = 50)
    private String modelo;

    @Column(name = "Cilindrada")
    private int cilindrada;

    @Enumerated(EnumType.STRING)
    @Column(name = "Tipo", length = 20)
    private TipoMoto tipo;

    @Column(name = "Color", length = 30)
    private String color;

    @Column(name = "Anio")
    private int anio;

    @Column(name = "Km")
    private int km;

    @Enumerated(EnumType.STRING)
    @Column(name = "Estado", nullable = false, length = 15)
    private Estado estado;

    @Column(name = "Precio", nullable = false)
    private double precio;

    @Column(name = "Disponible", nullable = false)
    private boolean disponible;

    // 1:1 con Sale. La clave ajena idMoto está en TVentas, por eso aquí va mappedBy.
    @OneToOne(mappedBy = "moto")
    private Sale venta; // null si la moto sigue en stock

    public Motorcycle() {
        this.disponible = true;
    }

    public Motorcycle(String bastidor, String marca, String modelo, int cilindrada, TipoMoto tipo,
                      String color, int anio, int km, Estado estado, double precio, boolean disponible) {
        this.bastidor = bastidor;
        this.marca = marca;
        this.modelo = modelo;
        this.cilindrada = cilindrada;
        this.tipo = tipo;
        this.color = color;
        this.anio = anio;
        this.km = km;
        this.estado = estado;
        this.precio = precio;
        this.disponible = disponible;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getBastidor() {
        return bastidor;
    }

    public void setBastidor(String bastidor) {
        this.bastidor = bastidor;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getCilindrada() {
        return cilindrada;
    }

    public void setCilindrada(int cilindrada) {
        this.cilindrada = cilindrada;
    }

    public TipoMoto getTipo() {
        return tipo;
    }

    public void setTipo(TipoMoto tipo) {
        this.tipo = tipo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public int getKm() {
        return km;
    }

    public void setKm(int km) {
        this.km = km;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public Sale getVenta() {
        return venta;
    }

    public void setVenta(Sale venta) {
        this.venta = venta;
    }

    @Override
    public String toString() {
        return "Motorcycle{id=" + id + ", bastidor='" + bastidor + "', marca='" + marca + "', model='" + modelo
                + "', cilindrada=" + cilindrada + ", tipo=" + tipo + ", color='" + color + "', anio=" + anio
                + ", km=" + km + ", estado=" + estado + ", precio=" + precio + ", disponible=" + disponible + "}";
    }
}
