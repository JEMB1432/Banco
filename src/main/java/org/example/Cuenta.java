package org.example;

public class Cuenta {
    private double saldo;
    private String nombre;

    public Cuenta(String nombre) {
        this.nombre = nombre;
        this.saldo = 0;
    }

    public void depositar(double monto){
        if(monto<=0){
            System.out.println("*- Ingrese un monto valido");
        }else{
            saldo += monto;
            System.out.println("*- Saldo depositado correctamente, Saldo: " + saldo);
        }
    }

    public void retirar(double monto){
        if(monto<=0){
            System.out.println("*- Ingrese un monto valido");
            return;
        }

        if(saldo>=monto){
            saldo -= monto;
            System.out.println("*- Saldo retirado correctamente, Saldo: " + saldo);
        }else {
            System.out.println("*- Saldo insuficiente");
        }
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
