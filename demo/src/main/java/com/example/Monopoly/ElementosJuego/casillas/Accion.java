
package com.example.Monopoly.ElementosJuego.casillas;

import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

public abstract class Accion extends Casilla {

    public Accion(String nombre, String inf, Jugador banca) {
        super (nombre, inf, banca, null);
    }

    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores) {
        return ("No tiene sentido describir la casilla " + getNombre());
    }

    @Override
    public abstract void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados);

}


