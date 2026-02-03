package com.example.Monopoly.ElementosJuego.edificios;

import com.example.Monopoly.DinamicaJuego.exceptions.NoEdificarException;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;

public final class Pista extends Edificio{

    // Constructor
    public Pista(String tipo, int numero, Jugador jug, double precio, int multiplicadoralquiler){
        super(tipo, numero, jug, precio, multiplicadoralquiler);
    }

    @Override
    public void condicionesEdificarExtra(Jugador jug, String tipoEdificio, int[] numEdificios) throws NoEdificarException {

        //// Comprobaciones sobre los edificios

        boolean sonDos = sonDos(jug);

        int numHoteles = numEdificios[1];
        int numPistas = numEdificios[3];

        // Si no tiene al menos 2 hoteles, no puede construir 1 pista
        if (!(numHoteles >= 2)) {
            throw new NoEdificarException("Todavía no tienes las hoteles suficientes para construir una pista de deporte. Debes tener al menos 2 hoteles");
        } else if (sonDos && numPistas == 2) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE PISTAS DE DEPORTE (2 pistas)\nPrueba a construir otro edificio");
        } else if (sonDos && numPistas == 3) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE PISTAS DE DEPORTE (3 pistas)\nPrueba a construir otro edificio");
        }

    }

}


