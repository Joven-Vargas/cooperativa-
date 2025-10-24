/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Asus
 */


public class Prestamo {
    private String numeroPrestamo;
    private String cedulaSocio;
    private double montoInicial;
    private double saldoPendiente;
    private int plazoMeses;
    private double tasaInteres;

    public Prestamo(String numeroPrestamo, String cedulaSocio, double montoInicial, int plazoMeses, double tasaInteres) {
        this.numeroPrestamo = numeroPrestamo;
        this.cedulaSocio = cedulaSocio;
        this.montoInicial = montoInicial;
        this.saldoPendiente = montoInicial;
        this.plazoMeses = plazoMeses;
        this.tasaInteres = tasaInteres;
    }

    public void realizarPago(double montoPago) {
        if (montoPago > 0 && montoPago <= saldoPendiente) {
            saldoPendiente -= montoPago;
        } else {
            System.out.println("Monto de pago inválido.");
        }
    }

    public double calcularCuotaMensual() {
        double tasaMensual = tasaInteres / 12;
        double cuota = (montoInicial * tasaMensual * Math.pow(1 + tasaMensual, plazoMeses)) 
                       / (Math.pow(1 + tasaMensual, plazoMeses) - 1);
        return cuota;
    }

    public double calcularInteresTotal() {
        return calcularCuotaMensual() * plazoMeses - montoInicial;
    }

    public void imprimir() {
        System.out.println("Préstamo: " + numeroPrestamo +
                           " | Monto Inicial: $" + String.format("%.2f", montoInicial) +
                           " | Saldo Pendiente: $" + String.format("%.2f", saldoPendiente) +
                           " | Plazo: " + plazoMeses + " meses" +
                           " | Tasa Interés: " + (tasaInteres*100) + "%" +
                           " | Cuota Mensual: $" + String.format("%.2f", calcularCuotaMensual()));
    }

    // Getters opcionales
    public double getSaldoPendiente() { return saldoPendiente; }
}

