package com.example.Monopoly.ElementosJuego.jugadores;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.ElementosJuego.Tablero;
import java.util.ArrayList;

public final class Esfinge extends Avatar{

    public Esfinge(int ascii, String nombre, Tablero tablero){
        super(ascii, nombre, "Esfinge", tablero);
    }
    
    public void moverEnAvanzado(Jugador jug, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas) {
    }

    public void moverseEspecial(Jugador jug, int casillasRecorridas, String sentido, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas) {
    }
}


