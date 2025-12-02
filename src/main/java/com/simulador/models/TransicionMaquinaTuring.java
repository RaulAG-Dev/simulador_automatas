package com.simulador.models;

public class TransicionMaquinaTuring {
    public String estadoDestino;
    public Character simboloEscritura;
    public Direccion direccionMovimiento;

    public TransicionMaquinaTuring(String estadoDestino, Character simboloEscritura, Direccion direccionMovimiento) {
        this.estadoDestino = estadoDestino;
        this.simboloEscritura = simboloEscritura;
        this.direccionMovimiento = direccionMovimiento;
    }
}
