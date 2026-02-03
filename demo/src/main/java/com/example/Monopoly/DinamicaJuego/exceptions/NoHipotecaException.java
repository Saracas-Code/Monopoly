package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion cuando no se puede hipotecar una propiedad.
 */
public class NoHipotecaException extends SituacionException{

    /**
     * @param mensaje detalle del error
     */
    public NoHipotecaException(String mensaje){
        super (mensaje);
    }
}


