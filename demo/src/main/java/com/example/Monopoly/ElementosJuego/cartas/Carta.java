package com.example.Monopoly.ElementosJuego.cartas;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;
import java.util.Collections;

public abstract class Carta {

    private ArrayList<String> baraja;

    public Carta(){
        baraja = new ArrayList<>();
    }

    //Getter
    public ArrayList<String> getBaraja() { return baraja; }

    //Setter
    public void setBaraja(ArrayList<String> baraja) { this.baraja = baraja; }
    public abstract void definirCartas();

    public void barajar(Jugador jug, ArrayList<Jugador> jugadores, Jugador banca, int dados, Tablero tablero){
        Collections.shuffle(baraja);
        Juego.consola.imprimir("Las cartas han sido barajadas");
        elegirCarta(jug, jugadores, banca, dados, tablero);
    }

    private void elegirCarta(Jugador jug,ArrayList<Jugador> jugadores, Jugador banca, int dados, Tablero tablero){
        int carta;

        do {
            System.out.print(jug.getNombre() + " elige una carta (1-6): ");

            carta = Juego.consola.leer();

        }while(carta < 1 || carta > 6);

        accion(jug, jugadores, carta-1, banca, dados, tablero);
    }

    public abstract void accion(Jugador jug, ArrayList<Jugador> jugadores, int carta, Jugador banca, int dados, Tablero tablero);
}


