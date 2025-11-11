package com.example.taller5.Model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Venta {
    private Client cliente;
    private Producto producto;
    private int cantidad;
    private double totalVenta;
    private LocalDateTime fechaHora;

    public Venta(Client cliente, Producto producto, int cantidad, double totalVenta) {
        this.cliente = cliente;
        this.producto = producto;
        this.cantidad = cantidad;
        this.totalVenta = totalVenta;
        this.fechaHora = LocalDateTime.now();
    }

    // Getters
    public Client getCliente() {
        return cliente;
    }

    public Producto getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double getTotalVenta() {
        return totalVenta;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }


    public String getHoraFormatted() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        return fechaHora.format(formatter);
    }

    public String getNombreCliente() {
        return cliente.getName();
    }

    public String getNombreProducto() {
        return producto.getName();
    }
}