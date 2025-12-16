package com.giuli.jueguito;

public class CantidadJugadores {
    private int cantidad;
    private final int minJugadores=3;

    public CantidadJugadores(int cantidadInicial){
        if(cantidad<minJugadores){
            cantidadInicial=minJugadores;
        }
        this.cantidad=cantidadInicial;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void aumentar(){
        cantidad++;
    }
    public void disminuir(){
        if(cantidad>minJugadores){
            cantidad--;
        }
    }
}
