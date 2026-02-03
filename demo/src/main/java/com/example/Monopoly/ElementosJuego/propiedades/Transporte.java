package com.example.Monopoly.ElementosJuego.propiedades;

import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

public final class Transporte extends Propiedad {

    private final double operacionDeTransporte;

    public Transporte (String nombre, double precioInicial, String inf, Jugador banca, double operacionDeTransporte) {
        super (nombre, inf, banca, precioInicial, null, 0);
        this.operacionDeTransporte = operacionDeTransporte;
    }

    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores){
        return """
               {
                  tipo: Transporte
                  propietario: %s
                  valor: %s
                  billete: %s
               } """.formatted(getPropietario().getNombre(), formato.format(getPrecioAct()), formato.format(getAlquilerAct()));
    }

    // Calcula por cuanto vale el alquiler respecto al numero de casillas de transporte que tiene el propietario
    @Override
    public double alquiler(Jugador propietario, Tablero tablero){

        int contador = 0;
        double multiplicador = 1;
        for (Casilla casilla : propietario.getPropiedades()) {
            if (casilla.getClass().getSimpleName().equals("Transporte"))
                contador++;
        }
        switch (contador){
            case 1 -> multiplicador = 1.25;
            case 2 -> multiplicador = 1.5;
            case 3 -> multiplicador = 1.75;
            case 4 -> multiplicador = 2;
        }
        return multiplicador * operacionDeTransporte;
    }

}


