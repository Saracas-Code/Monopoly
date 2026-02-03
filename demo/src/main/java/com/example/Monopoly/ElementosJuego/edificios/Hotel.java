package com.example.Monopoly.ElementosJuego.edificios;

import com.example.Monopoly.DinamicaJuego.exceptions.NoEdificarException;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;


public final class Hotel extends Edificio{

    // Constructor
    public Hotel(String tipo, int numero, Jugador jug, double precio, int multiplicadoralquiler){
        super(tipo, numero, jug, precio, multiplicadoralquiler);
    }

    @Override
    public void condicionesEdificarExtra(Jugador jug, String tipoEdificio, int[] numEdificios) throws NoEdificarException{

        //// Comprobaciones sobre los edificios

        boolean sonDos = sonDos(jug);

        int numCasas = numEdificios[0];
        int numHoteles = numEdificios[1];

        // Condiciones para construir una hotel, teniendo en cuenta solo los edificios

        if (sonDos && numHoteles == 2) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE HOTELES (2 hoteles)\nPrueba a construir otro edificio");
        } else if (!sonDos && numHoteles == 3) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE HOTELES (3 hoteles)\nPrueba a construir otro edificio");
        } else if (numCasas != 4) {
            throw new NoEdificarException("Todavía no tienes las casas suficientes para construir un hotel. Debes tener 4 casas");
        }

    }

}


