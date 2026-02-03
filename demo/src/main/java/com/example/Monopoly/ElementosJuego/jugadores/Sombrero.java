package com.example.Monopoly.ElementosJuego.jugadores;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.ElementosJuego.Tablero;
import java.util.ArrayList;

public final class Sombrero extends Avatar{

    public Sombrero(int ascii, String nombre, Tablero tablero){
        super(ascii, nombre, "Sombrero", tablero);
    }

    @Override
    public void moverEnAvanzado(Jugador jug, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas) {
    }
    @Override
    public void moverseEspecial(Jugador jug, int casillasRecorridas, String sentido, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas) {
    }
}


