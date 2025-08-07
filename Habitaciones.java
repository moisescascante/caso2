/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package casoestudiojava2;

/**
 *
 * @author moisescascante
 */
//Creacion Clase Habitacion
    public class Habitaciones {
    private final int numero;
    private String tipo; // Sencilla, doble.
    private double precio;
    private String estado; // Libre, Ocupada, Sucia

    public Habitaciones(int numero, String tipo, double precio, String estado) {
        this.numero = numero;
        this.tipo = tipo;
        this.precio = precio;
        this.estado = estado;
    }

    // Generando los getters y setters
    public int getNumero() {
        return numero;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    @Override
    public String toString() {
        return String.format("Habitación: %d, Tipo: %s, Precio: %.2f$, Estado: %s", numero, tipo, precio, estado);
    }
}