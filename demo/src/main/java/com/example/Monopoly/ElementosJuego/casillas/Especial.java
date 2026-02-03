package com.example.Monopoly.ElementosJuego.casillas;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

public final class Especial extends Casilla { // CASILLAS ESPECIALES (parking, carcel, salida, irCarcel)

    private double dineroEspecial;

    public Especial(String nombre, double dinero, String inf, Jugador banca) {
        super(nombre, inf, banca, null);
        dineroEspecial = dinero;                // Referencia a bote, salario y dineroEspecial para salir de la carcel (0 para irCarcel)
    }

    // Getter y setter del atributo
    public double getDineroEspecial() {
        return dineroEspecial;
    }
    public void setDineroEspecial (double dineroEspecial) {
        this.dineroEspecial = dineroEspecial;
    }

    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores){

        String anuncio="";
        Especial salida = (Especial) tablero.getCasilla(0);

        return switch (getNombre()) {
            case "Cárcel" -> """
                             {
                               salida: %s
                               jugadores: %s
                             } """.formatted(formato.format(0.25 * salida.dineroEspecial), toString(listaJugadores));
            case "Parking" -> """
                              {
                                bote: %s
                                jugadores: %s
                              } """.formatted(formato.format(salida.dineroEspecial), toString(listaJugadores, anuncio));
            default -> "No tiene sentido definir " + getNombre();
        };
    }

    // toString para Parking
    public String toString(ArrayList<Jugador> jugadores, String resultado) {
        for (Jugador jugador : jugadores) {
            if (jugador.getAvatar().getCasilla().getNombre().equals("Parking")) {
                resultado += ("[" + jugador.getNombre() + "] ");
            }
        }
        return resultado;
    }

    // toString para la Cárcel
    public String toString(ArrayList<Jugador> jugadores) {
        String resultado = " ";
        for (Jugador jugador : jugadores) {
            if (jugador.getEncarcelado()) {
                resultado += ("[" + jugador.getNombre() + ", " + jugador.getTurnosCarcel() + "] ");
            }
        }
        return resultado;

    }

    @Override
    public void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados) {

        // Si cae en IrCarcel, mandamos al jugador a la cárcel
        if (getNombre().equals("IrCarcel")) {
            Juego.consola.imprimir("El avatar se coloca en la casilla de Cárcel");
            jug.getAvatar().setCasilla(tablero.getCasilla(10));
            jug.setPosicion(10);
            jug.setEncarcelado(true);
            jug.setDobles(false);
            jug.getEstadisticas().setVecesEnLaCarcel();
        }

        // Informa de que no estás penalizado cuando caes en Cárcel
        else if (getNombre().equals("Cárcel") && !jug.getEncarcelado())
            Juego.consola.imprimir("Estás de visita en la cárcel");

            // Si cae en Parking, el jugador debe cobrar el bote
        else if (getNombre().equals("Parking")) {
            Juego.consola.imprimir("Por caer en la casilla Parking, el avatar recibe un bote de " + formato.format(dineroEspecial));
            jug.setFortuna(jug.getFortuna() + dineroEspecial);
            jug.getEstadisticas().setPremiosInversionesOBote(jug.getEstadisticas().getPremiosInversionesOBote() + dineroEspecial);
            dineroEspecial = 0;
        }
    }

}


