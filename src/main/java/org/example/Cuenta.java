package org.example;

public class Cuenta {
    private double saldo;
    private String nombre;

    public Cuenta(String nombre, double saldo) {
        this.nombre = nombre;
        this.saldo = saldo;
    }

    public boolean depositar(double monto){
        if(monto<=0){
            return false;
        }else{
            saldo += monto;
            return true;
        }
    }

    public boolean retirar(double monto){
        if(monto>0 && saldo>=monto){
            saldo -= monto;
            return true;
        }else {
            return false;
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
