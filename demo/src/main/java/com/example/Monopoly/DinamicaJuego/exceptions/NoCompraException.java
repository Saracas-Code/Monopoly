package com.example.Monopoly.DinamicaJuego.exceptions;

/**
 * Excepcion cuando no se puede comprar una propiedad.
 */
public class NoCompraException extends SituacionException{

     /**
      * @param mensaje detalle del error
      */
     public NoCompraException(String mensaje){
         super(mensaje);
     }
}


