package com.example.loginpractica;

public class Articulo {
    private int id;
    private String nombre;
    private double costo;
    private String fecha;

    public Articulo(int id, String nombre, double costo, String fecha) {
        this.id = id;
        this.nombre = nombre;
        this.costo = costo;
        this.fecha = fecha;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getCosto() {
        return costo;
    }

    public String getFecha() {
        return fecha;
    }
}