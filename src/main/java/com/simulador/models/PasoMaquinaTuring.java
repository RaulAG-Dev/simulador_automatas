package com.simulador.models;

public class PasoMaquinaTuring {
    public String estado;
    public String cinta;
    public int posicionCabezal;

    public PasoMaquinaTuring(String estado, String cinta, int posicionCabezal) {
        this.estado = estado;
        this.cinta = cinta;
        this.posicionCabezal = posicionCabezal;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(estado).append(": ");
        for (int i = 0; i < cinta.length(); i++) {
            if (i == posicionCabezal)
                sb.append("[").append(cinta.charAt(i)).append("]");
            else
                sb.append(cinta.charAt(i));
        }
        return sb.toString();
    }
}
