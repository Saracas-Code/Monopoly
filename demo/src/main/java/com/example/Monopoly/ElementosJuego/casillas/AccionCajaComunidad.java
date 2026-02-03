
package com.example.Monopoly.ElementosJuego.casillas;

import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.cartas.CartaCajaComunidad;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

public final class AccionCajaComunidad extends Accion{

    public AccionCajaComunidad(String nombre, String inf, Jugador banca) {
        super(nombre, inf, banca);
    }

    @Override
    public void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados) {
        CartaCajaComunidad cartas = new CartaCajaComunidad();
        cartas.barajar(jug, jugadores, banca, resultadoDados, tablero);
    }
}


