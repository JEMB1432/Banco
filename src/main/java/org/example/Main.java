package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Banco banco = new Banco();
        Cuenta c1 = new Cuenta("Usuario 1");
        banco.agregarCuenta(c1);
        int opc = 0;

        do{
            System.out.println("---------- MENU ----------");
            System.out.println("1. Depositar");
            System.out.println("2. Retirar");
            System.out.println("3. Consultar Saldo");
            System.out.println("0. Salir");
            opc = (int) ingresarNumero("");

            if(opc == 0)break;

            switch(opc){
                case 1:
                    c1.depositar(ingresarNumero("Ingrese el monto a depositar"));
                    break;
                case 2:
                    c1.retirar(ingresarNumero("Ingrese el monto a retirar"));
                    break;
                case 3:
                    System.out.println("Saldo: " + c1.getSaldo());
                    break;
                default:
                    System.out.println("Opcion no valida");
            }
        }while(opc!=0);


        System.out.println("\n------------------ Cuentas --------------------");
        for(Cuenta cuenta : banco.getCuentas()){
            System.out.println("Nombre: " + cuenta.getNombre() + "   Saldo: " + cuenta.getSaldo());
        }
    }

    private static double ingresarNumero(String mensaje){
        double dato = 0;
        boolean datoCorrecto = false;
        Scanner sc = new Scanner(System.in);
        do {
            try{
                System.out.println(mensaje);
                dato = sc.nextDouble();
                datoCorrecto = true;
            }catch(Exception e){
                System.out.println("Dato no valido");
                sc.nextLine();
            }
        }while (!datoCorrecto);
        return dato;
    }
}