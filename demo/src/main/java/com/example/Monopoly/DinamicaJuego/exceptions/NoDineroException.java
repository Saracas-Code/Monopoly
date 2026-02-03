package com.example.Monopoly.DinamicaJuego.exceptions;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;

/**
 * Excepcion lanzada cuando un jugador no tiene dinero suficiente.
 */
public class NoDineroException extends MonopolyException {


    /**
     * Marca al jugador en bancarrota y registra su deuda si procede.
     * @param mensaje detalle del error
     * @param jug jugador afectado
     * @param deuda cantidad adeudada
     */
    public NoDineroException(String mensaje, Jugador jug, double deuda) {

        super(mensaje);

        if(!jug.getEdificios().isEmpty() || !jug.getPropiedades().isEmpty()) {
            Juego.consola.imprimir("Puedes hipotecar alguna propiedad o vender edificios hasta saldar la deuda o declararte en bancarrota");
            jug.setDeuda(jug.getDeuda() + deuda);
            jug.setBancarrota(true);
        } else {
            Juego.consola.imprimir("Debe declararse en bancarrota");
            jug.setBancarrota(true);
        }
    }
}


