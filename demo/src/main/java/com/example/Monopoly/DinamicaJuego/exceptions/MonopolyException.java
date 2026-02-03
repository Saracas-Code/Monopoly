package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion base del juego.
 */
public class MonopolyException extends Exception {

    /**
     * @param mensaje detalle del error
     */
    public MonopolyException(String mensaje){
        super(mensaje);
    }
}


