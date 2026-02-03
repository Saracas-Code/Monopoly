package com.example.Monopoly.ElementosJuego.propiedades;

import java.util.ArrayList;

import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;

public final class Servicio extends Propiedad{

    public double factorServicio;

    public Servicio(String nombre, double precioInicial, String inf, Jugador banca, double factorServicio){
        super(nombre, inf, banca, precioInicial, null, 0);
        this.factorServicio = factorServicio;
    }

    // Calcula por cuanto hay que multiplicar el coste de la casilla servicios para pagar el alquiler
    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores){
        return """
              {
                 tipo: %s
                 propietario: %s
                 valor: %s
              }""".formatted(getPropietario().getNombre(), formato.format(getPrecioAct()));
    }

    @Override
    public double alquiler(Jugador propietario, Tablero  tablero){
        int contador = 0;
        double multiplicador = 1;
        for (Casilla casilla : propietario.getPropiedades()) {
            if (casilla instanceof Servicio)
                contador++;
        }
        switch (contador){
            case 1 -> multiplicador = 4;
            case 2 -> multiplicador = 10;
        }
        return multiplicador * factorServicio;
    }

}


