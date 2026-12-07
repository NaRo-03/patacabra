package com.motocenter.motocenter.modelo;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

/*
  Cliente del concesionario (tabla TClientes).
 */
@Entity
@Table(name = "TClientes")
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "Dni", nullable = false, unique = true, length = 9)
    private String dni;

    @Column(name = "Nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "Apellidos", length = 100)
    private String apellidos;

    @Column(name = "Email", length = 100)
    private String email;

    @Column(name = "Telefono", length = 15)
    private String telefono;

    @Column(name = "Direccion", length = 150)
    private String direccion;

    // 1:N con Venta. La clave ajena idCliente está en TVentas.
    @OneToMany(mappedBy = "cliente")
    private List<Venta> compras = new ArrayList<>();

    public Cliente() {
    }

    public Cliente(String dni, String nombre, String apellidos,
                   String email, String telefono, String direccion) {
        this.dni = dni;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.email = email;
        this.telefono = telefono;
        this.direccion = direccion;
    }

    /*
      Añade una compra al cliente y enlaza la venta con el cliente.
     */
    public void addCompra(Venta venta) {
        compras.add(venta);
        venta.setCliente(this);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Venta> getCompras() {
        return compras;
    }

    public void setCompras(List<Venta> compras) {
        this.compras = compras;
    }

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", dni='" + dni + "', nombre='" + nombre + "', apellidos='" + apellidos
                + "', email='" + email + "', telefono='" + telefono + "', direccion='" + direccion + "'}";
    }
}
