
package com.example.Monopoly.ElementosJuego.casillas;

import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.cartas.CartaSuerte;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

public final class AccionSuerte extends Accion {

    public AccionSuerte(String nombre, String inf, Jugador banca) {
        super(nombre, inf, banca);
    }

    @Override
    public void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados) {
        CartaSuerte cartas = new CartaSuerte();
        cartas.barajar(jug, jugadores, banca, resultadoDados, tablero);
    }

}


