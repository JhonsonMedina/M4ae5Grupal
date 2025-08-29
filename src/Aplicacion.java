import clases.Persona;
import clases.CuentaBancaria;

public class Aplicacion {
    public static void main(String[] args) {
        // Instancias
        Persona p1 = new Persona("Ana", 28);
        Persona p2 = new Persona("Luis", 35);
        Persona p3 = new Persona("María", 42);

        // Crear al menos tres instancias de CuentaBancaria asociando cada una con una Persona
        CuentaBancaria c1 = new CuentaBancaria(1000.0, p1);
        CuentaBancaria c2 = new CuentaBancaria(500.0, p2);
        CuentaBancaria c3 = new CuentaBancaria(2500.0, p3);

        // Realizar operaciones de depósito y retiro
        c1.depositar(250.0);     // 1250
        c1.retirar(300.0);       // 950

        c2.depositar(400.0);     // 900
        c2.retirar(150.0);       // 750

        c3.depositar(1000.0);    // 3500
        c3.retirar(500.0);       // 3000

        // Imprime el saldo actual de cada cuenta
        System.out.println("Saldo cuenta c1: $" + c1.getSaldo());
        System.out.println("Saldo cuenta c2: $" + c2.getSaldo());
        System.out.println("Saldo cuenta c3: $" + c3.getSaldo());

        // Ejecuta imprimeInformacionDeTodasLasCuentas()
        CuentaBancaria.imprimeInformacionDeTodasLasCuentas();
    }
}
