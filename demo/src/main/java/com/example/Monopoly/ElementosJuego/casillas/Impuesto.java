package com.example.Monopoly.ElementosJuego.casillas;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

public final class Impuesto extends Casilla{

    private final double precio;

    public Impuesto(String nombre, double dinero, String inf, Jugador banca) {
        super(nombre, inf, banca, null);
        precio = dinero;
    }

    // Getter y setter del atributo
    public double getPrecio() {
        return precio;
    }
//    public void setPrecio (double precio) {this.precio = precio;}

    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores){
        return """
              {
                tipo: Impuesto
                a pagar: %s
              }""".formatted(formato.format(precio));
    }

    @Override
    public void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultado) {

        Juego.consola.imprimir("Por caer en la casilla " + getNombre() + " debes pagar: " + formato.format(precio));
        if ((jug.getFortuna() - precio) < 0) {
            try {
                jugNoPaga(jug, precio);
            } catch (NoDineroException noDineroException) {
                Juego.consola.imprimir(noDineroException.getMessage());
            }
        }
        else {
            Especial parking = (Especial) tablero.getCasilla(20);
            jug.setFortuna(jug.getFortuna() - precio);
            jug.getEstadisticas().setPagoTasasEImpuestos(jug.getEstadisticas().getPagoTasasEImpuestos() + precio);
            parking.setDineroEspecial(parking.getDineroEspecial() + precio);
            jug.printFortuna();
        }
    }
}


