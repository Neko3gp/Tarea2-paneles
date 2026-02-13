package com.fing.app.models;

public class Producto {

	private String nombre;
    private double precio;
    
    
    public Producto(String nom, double precio) {
    	
    	
    	nombre = nom;
    	this.precio = precio;
    }
    
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getPrecio() {
		return precio;
	}
	public void setPrecio(double precio) {
		this.precio = precio;
	}
    
}
