package com.example.taller5.Model;

public class Producto {
    private String nombre;
    private String codigo;
    private String descripción;
    private double precio;
    public Producto(String nombre,String codigo,String descripción, double precio){
        this.nombre=nombre;
        this.codigo = codigo;
        this.descripción = descripción;
        this.precio = precio;
    }
    public String getName() { return nombre; }

    public void setName(String nombre) { this.nombre=nombre;}

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getDescripcion() {
        return descripción;
    }

    public void setDescripcion(String descripcion) {
        this.descripción = descripcion;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return nombre+" "+codigo+" "+descripción+" "+precio;
    }
}
