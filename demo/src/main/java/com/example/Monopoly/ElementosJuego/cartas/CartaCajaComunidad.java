package com.example.Monopoly.ElementosJuego.cartas;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.util.Constantes;
import java.text.DecimalFormat;
import java.util.ArrayList;

public final class CartaCajaComunidad extends Carta{

    public CartaCajaComunidad(){
        super();
        definirCartas();
    }

    @Override
    public void definirCartas(){
        ArrayList<String> baraja = new ArrayList<>();
        baraja.add("Paga " + Constantes.CENA_SICILIA + "€ por una cena en el SiciliaInBocca");
        baraja.add("Te investigan por fraude de identidad. Ve a la Cárcel directamente");
        baraja.add("Devolución de Hacienda. Cobras " + Constantes.DEVOLUCION_HACIENDA + "€");
        baraja.add("Alquilas a tus compañeros una villa en Sanxenxo durante una semana. Paga " + Constantes.VILLA_SANXENXO + "€ a cada jugador");
        baraja.add("Recibes " + Constantes.BENEFICIOS_JET + "€ de beneficios por alquilar los servicios de tu jet privado");
        baraja.add("Ve a CampusSur para ir a estudiar a la Conchi. Si pasas por la casilla de Salida, cobra el salario");

        setBaraja(baraja);
    }
    // Formato para escribir doubles con 2 decimales
    DecimalFormat formato = new DecimalFormat("0.00");

    @Override
    public void accion(Jugador jug, ArrayList<Jugador> jugadores, int carta, Jugador banca, int dados, Tablero tablero){
        Juego.consola.imprimir("La acción de la carta seleccionada es: " + getBaraja().get(carta));
        switch(getBaraja().get(carta)){
            case "Paga " + Constantes.CENA_SICILIA + "€ por una cena en el SiciliaInBocca" -> {
                if((jug.getFortuna() - Constantes.CENA_SICILIA) < 0){
                    try { tablero.getCasilla(0).jugNoPaga(jug, Constantes.CENA_SICILIA);}
                    catch(NoDineroException noDineroException) { Juego.consola.imprimir(noDineroException.getMessage()); }
                }
                else {
                    jug.setFortuna(jug.getFortuna() - Constantes.CENA_SICILIA);
                    jug.getEstadisticas().setPagoTasasEImpuestos(jug.getEstadisticas().getPagoTasasEImpuestos() + Constantes.CENA_SICILIA);
                    jug.printFortuna();
                }
            }
            case "Te investigan por fraude de identidad. Ve a la Cárcel directamente" -> {
                jug.getAvatar().setCasilla(tablero.getCasilla(10));
                jug.setPosicion(10);
                jug.setEncarcelado(true);
                jug.setContadorLanzamientos(0);
                jug.setTurnosCarcel(0);
                jug.setDobles(false);
                jug.getEstadisticas().setVecesEnLaCarcel();
            }
            case "Devolución de Hacienda. Cobras " + Constantes.DEVOLUCION_HACIENDA + "€" -> {
                jug.setFortuna(jug.getFortuna() + Constantes.DEVOLUCION_HACIENDA);
                jug.getEstadisticas().setPremiosInversionesOBote(jug.getEstadisticas().getPremiosInversionesOBote() + Constantes.DEVOLUCION_HACIENDA);
                jug.printFortuna();
            }
            case "Alquilas a tus compañeros una villa en Sanxenxo durante una semana. Paga " + Constantes.VILLA_SANXENXO + "€ a cada jugador" -> {
                if((jug.getFortuna() - (jugadores.size()-1)*Constantes.VILLA_SANXENXO) < 0) {
                    try { tablero.getCasilla(0).jugNoPaga(jug, (jugadores.size()-1)*Constantes.VILLA_SANXENXO);}
                    catch (NoDineroException noDineroException) { Juego.consola.imprimir(noDineroException.getMessage()); }
                }
                else {
                    for (Jugador jugador : jugadores) {
                        if(jugador.getAvatar().getID() != jug.getAvatar().getID()) {
                            jugador.setFortuna(jugador.getFortuna() + Constantes.VILLA_SANXENXO);
                            Juego.consola.imprimir("La fortuna actual de " + jugador.getNombre() + " es " + formato.format(jugador.getFortuna()));
                            jug.setFortuna(jug.getFortuna() - Constantes.VILLA_SANXENXO);
                            jug.getEstadisticas().setPagoTasasEImpuestos(jug.getEstadisticas().getPagoTasasEImpuestos() + Constantes.VILLA_SANXENXO);
                        }
                    }
                    jug.printFortuna();
                }
            }
            case "Recibes " + Constantes.BENEFICIOS_JET + "€ de beneficios por alquilar los servicios de tu jet privado" -> {
                jug.setFortuna(jug.getFortuna() + Constantes.BENEFICIOS_JET);
                jug.getEstadisticas().setPremiosInversionesOBote(jug.getEstadisticas().getPremiosInversionesOBote() + Constantes.BENEFICIOS_JET);
                jug.printFortuna();
            }
            case "Ve a CampusSur para ir a estudiar a la Conchi. Si pasas por la casilla de Salida, cobra el salario" -> {
                Casilla destino;
                if (jug.getPosicion() == 17 || jug.getPosicion() == 33)
                    destino = jug.getAvatar().moverEnBasico(jug.getPosicion() + (40 - jug.getPosicion() + 6), jug, jugadores, tablero);
                else
                    destino = jug.getAvatar().moverEnBasico(6, jug, jugadores, tablero);
                jug.setPosicion(6);
                jug.getAvatar().setCasilla(destino);
                destino.tratarCasilla(jug, jugadores, tablero, banca, dados);
            }
        }
    }
}


