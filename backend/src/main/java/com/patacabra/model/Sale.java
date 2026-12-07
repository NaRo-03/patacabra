package com.patacabra.model;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/*
  Sale de una moto a un cliente (tabla TVentas).
  Las claves ajenas idCliente e idMoto se representan como objetos.
 */
@Entity
@Table(name = "TVentas")
public class Sale {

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

    // N:1 con Customer -> columna idCliente (NOT NULL)
    @ManyToOne(optional = false)
    @JoinColumn(name = "idCliente", nullable = false)
    private Customer cliente;

    // 1:1 con Motorcycle -> columna idMoto (NOT NULL y UNIQUE: una moto solo se vende una vez)
    @OneToOne(optional = false)
    @JoinColumn(name = "idMoto", nullable = false, unique = true)
    private Motorcycle moto;

    // 1:N con SaleLine. Las líneas se guardan y se borran junto con la venta.
    @OneToMany(mappedBy = "venta", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<SaleLine> lineas = new ArrayList<>();

    public Sale() {
    }

    public Sale(LocalDate fecha, double precioFinal, FormaPago formaPago, Customer cliente, Motorcycle moto) {
        this.fecha = fecha;
        this.precioFinal = precioFinal;
        this.formaPago = formaPago;
        this.cliente = cliente;
        this.moto = moto;
    }

    /*
      Añade una línea (accesorio) a la venta y enlaza la línea con la venta.
     */
    public void addLinea(SaleLine linea) {
        lineas.add(linea);
        linea.setVenta(this);
    }

    /*
      Suma de los importes de los accesorios.
     */
    public double getTotalAccesorios() {
        double total = 0;
        for (SaleLine l : lineas) {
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

    public Customer getCliente() {
        return cliente;
    }

    public void setCliente(Customer cliente) {
        this.cliente = cliente;
    }

    public Motorcycle getMoto() {
        return moto;
    }

    public void setMoto(Motorcycle moto) {
        this.moto = moto;
    }

    public List<SaleLine> getLineas() {
        return lineas;
    }

    public void setLineas(List<SaleLine> lineas) {
        this.lineas = lineas;
    }

    @Override
    public String toString() {
        return "Sale{id=" + id + ", fecha=" + fecha
                + ", cliente=" + (cliente != null ? cliente.getNombre() + " " + cliente.getApellidos() : "null")
                + ", moto=" + (moto != null ? moto.getBastidor() : "null")
                + ", precioFinal=" + precioFinal + ", formaPago=" + formaPago + "}";
    }
}
