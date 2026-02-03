package com.example.Monopoly.ElementosJuego.edificios;

import com.example.Monopoly.DinamicaJuego.exceptions.NoEdificarException;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;

public final class Casa extends Edificio{

    // Constructor
    public Casa(String tipo, int numero, Jugador jug, double precio, int multiplicadoralquiler){
        super(tipo, numero, jug, precio, multiplicadoralquiler);
    }

    @Override
    public void condicionesEdificarExtra(Jugador jug, String tipoEdificio, int[] numEdificios) throws NoEdificarException {

        //// Comprobaciones sobre los edificios

        boolean sonDos = sonDos(jug);

        int numCasas = numEdificios[0];
        int numHoteles = numEdificios[1];

        // Condiciones para construir una casa, teniendo en cuenta solo los edificios

        if (numCasas == 4) {
            throw new NoEdificarException("Ya tienes 4 casas, solo puedes construir un hotel");
        } else if (sonDos && numHoteles == 2 && numCasas == 2) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE CASAS (2 casas teniendo 2 hoteles)\nPrueba a construir otro edificio");
        } else if (!sonDos && numHoteles == 3 && numCasas == 3) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE CASAS (3 casas teniendo 3 hoteles)\nPrueba a construir otro edificio");
        }


    }

}


