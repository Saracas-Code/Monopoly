package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion cuando no se puede vender.
 */
public class NoVentaException extends SituacionException{

    /**
     * @param mensaje detalle del error
     */
    public NoVentaException(String mensaje) {
        super (mensaje);
    }

}


