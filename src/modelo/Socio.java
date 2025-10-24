/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Asus
 */


public class Socio {
    private String cedula;
    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;
    private double saldoTotal;

    public Socio(String cedula, String nombre, String apellido, String telefono, String direccion) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.telefono = telefono;
        this.direccion = direccion;
        this.saldoTotal = 0.0;
    }

    public void agregarSaldo(double monto) {
        if (monto > 0) saldoTotal += monto;
    }

    public void imprimir() {
        System.out.println("Socio: " + nombre + " " + apellido + " | Saldo: $" + saldoTotal);
    }

    // Getters y setters omitidos para brevedad
}

