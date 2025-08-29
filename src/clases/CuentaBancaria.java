package clases;

import java.util.ArrayList;
import java.util.Random;

public class CuentaBancaria {
    private double saldo;
    private Persona titular;
    private int numeroCuenta;

    // Atributo estático para llevar control de todas las cuentas creadas
    private static ArrayList<CuentaBancaria> listaDeCuentasBancarias = new ArrayList<>();

    // Constructor: saldo y titular recibidos; número de cuenta generado (6 dígitos)
    public CuentaBancaria(double saldo, Persona titular) {
        this.saldo = saldo;
        this.titular = titular;
        this.numeroCuenta = generarNumeroCuenta();
        // Registro de la nueva cuenta en la lista estática
        listaDeCuentasBancarias.add(this);
    }

    // Generación de un número de cuenta de 6 dígitos
    private int generarNumeroCuenta() {
        Random rnd = new Random();
        return 100000 + rnd.nextInt(900000);
    }

    // Getters y Setters
    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public Persona getTitular() {
        return titular;
    }

    public void setTitular(Persona titular) {
        this.titular = titular;
    }

    public int getNumeroCuenta() {
        return numeroCuenta;
    }

    // Métodos de negocio
    public void depositar(double monto) {
        if (monto > 0) {
            saldo += monto;
        }
    }

    public boolean retirar(double monto) {
        if (monto <= 0) return false;
        if (saldo >= monto) {
            saldo -= monto;
            return true;
        }
        return false;
    }

    // Despliegue de información de la cuenta, incluyendo titular
    public void despliegaInformacion() {
        System.out.println("Cuenta #" + numeroCuenta);
        System.out.println("Titular: " + titular.getNombre());
        System.out.println("Saldo: $" + saldo);
    }

    // Método estático para imprimir todas las cuentas
    public static void imprimeInformacionDeTodasLasCuentas() {
        System.out.println("=== Todas las cuentas bancarias ===");
        for (CuentaBancaria c : listaDeCuentasBancarias) {
            c.despliegaInformacion();
            System.out.println("-------------------------");
        }
    }
}
