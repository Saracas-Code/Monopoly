package com.example.Monopoly.ElementosJuego.jugadores;

import java.util.ArrayList;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;

public final class Coche extends Avatar{

    // Constructor
    public Coche(int ascii, String nombre, Tablero tablero){
        super(ascii, nombre,"Coche", tablero);
    }

    @Override
    public void moverEnAvanzado(Jugador jug, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas){
        // Si saca dados > 4, se mueve normal y puede lanzar dados 3 veces más siempre que el resultado siga siendo mayor que 4
        if (dados > 4) {
            if (jug.getContadorLanzamientos() <= 4) {
                Juego.consola.imprimir("Puedes volver a lanzar los dados");
                jug.getAvatar().setVolver_tirar(true);

            }
            else jug.getAvatar().setVolver_tirar(false);

            moverseEspecial (jug, dados, "avanza", dados, jugadores, tablero, banca, estadisticas);

        } else {
            Juego.consola.imprimir("El valor de tus dados es "+ dados +" por lo que se te penalizará sin tirar las próximas 2 rondas");
            jug.getAvatar().setTurnos_sin_tirar(3);     //No puede volver a tirar los dados durante 2 turnos
            jug.getAvatar().setVolver_tirar(false);
            jug.setDobles(false);

            moverseEspecial (jug, dados, "retrocede", dados, jugadores, tablero, banca, estadisticas);
        }
    }
    @Override
    public void moverseEspecial (Jugador jug, int casillasRecorridas, String sentido, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas) {

        Casilla origen = tablero.getArrayCasillas().get(jug.getPosicion());
        Casilla destino;

        if(sentido.equals("retrocede")){
            moverseAtras(jug, casillasRecorridas);
            destino = moverEnBasico(jug.getPosicion(), jug, jugadores, tablero);
        } else
            destino = moverEnBasico(jug.getPosicion() + casillasRecorridas, jug, jugadores, tablero);

        jug.getAvatar().setCasilla(destino);
        Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " "  + sentido + " otras " + casillasRecorridas + " posicion(es), desde " + origen.getNombre() + " hasta " + jug.getAvatar().getCasilla().getNombre());
        destino.tratarCasilla(jug, jugadores, tablero, banca, dados);
    }
}


