package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion cuando no se permite edificar.
 */
public class NoEdificarException extends SituacionException{

    /**
     * @param mensaje detalle del error
     */
    public NoEdificarException(String mensaje){
        super (mensaje);
    }

}


