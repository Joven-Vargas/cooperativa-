/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Asus
 */


public class CuentaAhorro {
    private String numeroCuenta;
    private String cedulaSocio;
    private double saldo;
    private String tipoCuenta;
    private double tasaInteres;

    public CuentaAhorro(String numeroCuenta, String cedulaSocio, String tipoCuenta, double tasaInteres) {
        this.numeroCuenta = numeroCuenta;
        this.cedulaSocio = cedulaSocio;
        this.tipoCuenta = tipoCuenta;
        this.saldo = 0.0;
        this.tasaInteres = tasaInteres;
    }

    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        } else {
            System.out.println("Monto a depositar inválido.");
        }
    }

    public void retirar(double monto) {
        if (monto > 0 && monto <= saldo) {
            saldo -= monto;
        } else {
            System.out.println("Monto a retirar inválido o fondos insuficientes.");
        }
    }

    public void calcularInteres() {
        double interes = saldo * tasaInteres;
        saldo += interes;
    }

    public void imprimir() {
        System.out.println("Cuenta: " + numeroCuenta +
                           " | Tipo: " + tipoCuenta +
                           " | Saldo: $" + String.format("%.2f", saldo) +
                           " | Interés: " + (tasaInteres*100) + "%");
    }

    // Getters y setters opcionales
    public String getNumeroCuenta() { return numeroCuenta; }
    public double getSaldo() { return saldo; }
}
