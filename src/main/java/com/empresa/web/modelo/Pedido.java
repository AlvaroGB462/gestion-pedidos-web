package com.empresa.web.modelo;

import java.math.BigDecimal;

public class Pedido {

    private Long id;
    private String nombreCliente;
    private String contactoCliente;
    private BigDecimal montoTotal;
    private String estado; // Estado como String para interactuar con la API

    // Constructor vacío necesario para Spring y Thymeleaf
    public Pedido() {
    }

    // Constructor con todos los campos (útil para pruebas o mapeo manual)
    public Pedido(Long id, String nombreCliente, String contactoCliente, BigDecimal montoTotal, String estado) {
        this.id = id;
        this.nombreCliente = nombreCliente;
        this.contactoCliente = contactoCliente;
        this.montoTotal = montoTotal;
        this.estado = estado;
    }

    // Getters y setters para acceso y modificación de los campos
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public String getContactoCliente() {
        return contactoCliente;
    }

    public void setContactoCliente(String contactoCliente) {
        this.contactoCliente = contactoCliente;
    }

    public BigDecimal getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigDecimal montoTotal) {
        this.montoTotal = montoTotal;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
