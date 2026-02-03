package com.example.Monopoly.ElementosJuego.edificios;

import com.example.Monopoly.DinamicaJuego.exceptions.NoEdificarException;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;

public final class Piscina extends Edificio{

    // Constructor
    public Piscina(String tipo, int numero, Jugador jug, double precio, int multiplicadoralquiler){
        super(tipo, numero, jug, precio, multiplicadoralquiler);
    }

    @Override
    public void condicionesEdificarExtra(Jugador jug, String tipoEdificio, int[] numEdificios) throws NoEdificarException {

        //// Comprobaciones sobre los edificios

        boolean sonDos = sonDos(jug);

        int numCasas = numEdificios[0];
        int numHoteles = numEdificios[1];
        int numPiscinas = numEdificios[2];

        // Si no tiene al menos 2 Piscinas y 1 hotel (y no has construido ya una piscina), no puede construir 1 piscina
        if (!(numCasas >= 2 && numHoteles >= 1) && numPiscinas == 0) {
            throw new NoEdificarException("Todavía no tienes los edificios suficientes para construir un piscina. Debes tener al menos 2 casas y 1 hotel");
        } else if (sonDos && numPiscinas == 2) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE PISCINAS (2 piscinas)\nPrueba a construir otro edificio");
        } else if (!sonDos && numPiscinas == 3) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE PISCINAS (3 piscinas)\nPrueba a construir otro edificio");
        }
    }

}


