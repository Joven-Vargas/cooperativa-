/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import modelo.CuentaAhorro;
import modelo.Prestamo;
import modelo.Socio;

/**
 *
 * @author Asus
 */



public class Main {

    public static void main(String[] args) {

        System.out.println("=== SISTEMA DE COOPERATIVA ===\n");

        // ===== CREAR SOCIOS =====
        Socio s1 = new Socio("0912345678", "Juan", "Pérez", "0987654321", "Av. Principal #123");
        Socio s2 = new Socio("0923456789", "María", "González", "0976543210", "Calle Secundaria #456");
        Socio s3 = new Socio("0934567890", "Carlos", "Rodríguez", "0965432109", "Av. Central #789");

        s1.agregarSaldo(1500);
        s2.agregarSaldo(2300.5);
        s3.agregarSaldo(1800.75);

        Socio[] socios = {s1, s2, s3};

        // ===== CREAR CUENTAS DE AHORRO =====
        CuentaAhorro c1 = new CuentaAhorro("AH-001", "0912345678", "Ahorros Básicos", 0.02);
        CuentaAhorro c2 = new CuentaAhorro("AH-002", "0923456789", "Ahorros Premium", 0.035);
        CuentaAhorro c3 = new CuentaAhorro("AH-003", "0934567890", "Ahorros Programados", 0.025);

        c1.depositar(500);
        c2.depositar(1500);
        c3.depositar(800);
        c3.retirar(200);

        CuentaAhorro[] cuentas = {c1, c2, c3};

        // ===== CREAR PRÉSTAMOS =====
        Prestamo p1 = new Prestamo("PR-001", "0912345678", 5000, 12, 0.10);
        Prestamo p2 = new Prestamo("PR-002", "0923456789", 10000, 24, 0.12);
        Prestamo p3 = new Prestamo("PR-003", "0934567890", 3000, 6, 0.08);

        p1.realizarPago(500);
        p2.realizarPago(600);
        p3.realizarPago(550);

        Prestamo[] prestamos = {p1, p2, p3};

        // ===== VISTA PRINCIPAL =====
        System.out.println("--- SOCIOS ---");
        for (Socio s : socios) {
            s.imprimir();
        }

        System.out.println("--- CUENTAS DE AHORRO ---");
        for (CuentaAhorro c : cuentas) {
            c.imprimir();
        }

        System.out.println("--- PRÉSTAMOS ---");
        for (Prestamo p : prestamos) {
            p.imprimir();
        }

        System.out.println("=== FIN DEL SISTEMA ===");
    }
}

