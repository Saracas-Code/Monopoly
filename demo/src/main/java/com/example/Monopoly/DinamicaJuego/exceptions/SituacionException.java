package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion para situaciones invalidas de juego.
 */
public class SituacionException extends MonopolyException {

    /**
     * @param mensaje detalle del error
     */
    public SituacionException (String mensaje) {
        super (mensaje);
    }

}


