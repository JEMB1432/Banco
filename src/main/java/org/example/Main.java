package org.example;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();

        Cuenta c1 = new Cuenta("Usuario 1");
        banco.agregarCuenta(c1);

        c1.depositar(500);
        c1.retirar(600);
        c1.retirar(56.20);

        System.out.println("---------------------------------------\n");

        Cuenta c2 = new Cuenta("Usuario 2");
        banco.agregarCuenta(c2);

        c2.depositar(15000);
        c2.retirar(600);
        c2.retirar(56.20);

        System.out.println("\n------------------ Cuentas --------------------");
        for(Cuenta cuenta : banco.getCuentas()){
            System.out.println("Nombre: " + cuenta.getNombre() + "   Saldo: " + cuenta.getSaldo());
        }
    }
}