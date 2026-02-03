package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion cuando un trato no es valido.
 */
public class NoTratoException extends SituacionException {

    /**
     * @param mensaje detalle del error
     */
    public NoTratoException(String mensaje){
        super(mensaje);
    }

}


