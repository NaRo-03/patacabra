package com.motocenter.motocenter.modelo;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*
  Venta de una moto a un cliente (tabla TVentas).
  Las claves ajenas idCliente e idMoto se representan como objetos.
 */
@Entity
@Table(name = "TVentas")
public class Venta {

    public enum FormaPago {
        CONTADO, FINANCIACION, TARJETA
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Fecha", nullable = false)
    private LocalDate fecha;

    @Column(name = "PrecioFinal", nullable = false)
    private double precioFinal;

    @Enumerated(EnumType.STRING)
    @Column(name = "FormaPago", nullable = false, length = 15)
    private FormaPago formaPago;

    // N:1 con Cliente -> columna idCliente (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idCliente", nullable = false)
    private Cliente cliente;

    // 1:1 con Moto -> columna idMoto (NOT NULL y UNIQUE: una moto solo se vende una vez)
    @OneToOne(optional = false)
    @JoinColumn(name = "idMoto", nullable = false, unique = true)
    private Moto moto;

    // 1:N con LineaVenta. Las líneas se guardan y se borran junto con la venta.
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<LineaVenta> lineas = new ArrayList<>();

    public Venta() {
    }

    public Venta(LocalDate fecha, double precioFinal, FormaPago formaPago, Cliente cliente, Moto moto) {
        this.fecha = fecha;
        this.precioFinal = precioFinal;
        this.formaPago = formaPago;
        this.cliente = cliente;
        this.moto = moto;
    }

    /*
      Añade una línea (accesorio) a la venta y enlaza la línea con la venta.
     */
    public void addLinea(LineaVenta linea) {
        lineas.add(linea);
        linea.setVenta(this);
    }

    /*
      Suma de los importes de los accesorios.
     */
    public double getTotalAccesorios() {
        double total = 0;
        for (LineaVenta l : lineas) {
            total += l.getSubtotal();
        }
        return total;
    }

    /*
      Total de la venta: precio de la moto + accesorios.
     */
    public double getTotal() {
        return precioFinal + getTotalAccesorios();
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

    public FormaPago getFormaPago() {
        return formaPago;
    }

    public void setFormaPago(FormaPago formaPago) {
        this.formaPago = formaPago;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Moto getMoto() {
        return moto;
    }

    public void setMoto(Moto moto) {
        this.moto = moto;
    }

    public List<LineaVenta> getLineas() {
        return lineas;
    }

    public void setLineas(List<LineaVenta> lineas) {
        this.lineas = lineas;
    }

    @Override
    public String toString() {
        return "Venta{id=" + id + ", fecha=" + fecha
                + ", cliente=" + (cliente != null ? cliente.getNombre() + " " + cliente.getApellidos() : "null")
                + ", moto=" + (moto != null ? moto.getBastidor() : "null")
                + ", precioFinal=" + precioFinal + ", formaPago=" + formaPago + "}";
    }
}
