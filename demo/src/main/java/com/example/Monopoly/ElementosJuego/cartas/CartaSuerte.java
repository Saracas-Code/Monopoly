package com.example.Monopoly.ElementosJuego.cartas;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import com.example.Monopoly.ElementosJuego.util.Constantes;
import java.text.DecimalFormat;
import java.util.ArrayList;

//Subclase de Cartas
public final class CartaSuerte extends Carta {

    public CartaSuerte(){
        super();
        definirCartas();
    }

    // Formatos para escribir double con 2 decimales
    DecimalFormat formato = new DecimalFormat("0.00");

    @Override
    public void definirCartas(){
        ArrayList<String> baraja = new ArrayList<>();
        baraja.add("Ve a PlazaRoja. Si pasas por la casilla de Salida, cobra el salario");
        baraja.add("Los acreedores te persiguen por impago. Ve a la Cárcel directamente");
        baraja.add("¡Has ganado el Gordo de Navidad! Recibe " + Constantes.GORDO_NAVIDAD +"€");
        baraja.add("Paga " + Constantes.MATRICULA_PELETEIRO + "€ por matricularte en Peleteiro");
        baraja.add("El aumento del impuesto sobre bienes inmuebles afecta a todas tus propiedades. Paga " + Constantes.IMPUESTO_CASA + "€ por casa, " + Constantes.IMPUESTO_HOTEL + "€ por hotel, " + Constantes.IMPUESTO_PISCINA + "€ por piscina y " + Constantes.IMPUESTO_PISTA + "€ por pista de deportes");
        baraja.add("¡Hora punta de tráfico! Retrocede tres casillas");

        setBaraja(baraja);
    }

    private int impuestoInmuebles (int i) {
        return switch (i) {
            case 0 -> Constantes.IMPUESTO_CASA;
            case 1 -> Constantes.IMPUESTO_HOTEL;
            case 2 -> Constantes.IMPUESTO_PISCINA;
            case 3 -> Constantes.IMPUESTO_PISTA;
            default -> 0;
        };
    }

    @Override
    public void accion(Jugador jug, ArrayList<Jugador> jugadores, int carta, Jugador banca, int dados, Tablero tablero) {
        Juego.consola.imprimir("La acción de la carta seleccionada es: " + getBaraja().get(carta));

        switch (getBaraja().get(carta)) {
            case "Ve a PlazaRoja. Si pasas por la casilla de Salida, cobra el salario" -> {
                Casilla destino;
                if (jug.getPosicion() == 22)
                    destino = jug.getAvatar().moverEnBasico(jug.getPosicion() + (40 - jug.getPosicion() + 19), jug, jugadores, tablero);
                else
                    destino = jug.getAvatar().moverEnBasico(19, jug, jugadores, tablero);

                jug.getAvatar().setCasilla(destino);
                destino.tratarCasilla(jug, jugadores, tablero, banca, dados);
            }
            case "Los acreedores te persiguen por impago. Ve a la Cárcel directamente" -> {
                jug.getAvatar().setCasilla(tablero.getCasilla(10));
                jug.setPosicion(10);
                jug.setEncarcelado(true);
                jug.setContadorLanzamientos(0);
                jug.setTurnosCarcel(0);
                jug.setDobles(false);
                jug.getEstadisticas().setVecesEnLaCarcel();
            }
            case "¡Has ganado el Gordo de Navidad! Recibe " + Constantes.GORDO_NAVIDAD +"€" -> {
                jug.setFortuna(jug.getFortuna() + Constantes.GORDO_NAVIDAD);
                jug.getEstadisticas().setPremiosInversionesOBote(jug.getEstadisticas().getPremiosInversionesOBote() + Constantes.GORDO_NAVIDAD);
                jug.printFortuna();
            }
            case "Paga " + Constantes.MATRICULA_PELETEIRO + "€ por matricularte en Peleteiro" -> {
                if((jug.getFortuna() - Constantes.MATRICULA_PELETEIRO) < 0) {
                    try {
                        tablero.getCasilla(0).jugNoPaga(jug, Constantes.MATRICULA_PELETEIRO);
                    } catch (NoDineroException noDineroException){
                        Juego.consola.imprimir(noDineroException.getMessage());
                    }
                }
                else {
                    jug.setFortuna(jug.getFortuna() - Constantes.MATRICULA_PELETEIRO);
                    jug.getEstadisticas().setPagoTasasEImpuestos(jug.getEstadisticas().getPagoTasasEImpuestos() + Constantes.MATRICULA_PELETEIRO);
                    jug.printFortuna();
                }
            }
            case "El aumento del impuesto sobre bienes inmuebles afecta a todas tus propiedades. Paga " + Constantes.IMPUESTO_CASA + "€ por casa, " + Constantes.IMPUESTO_HOTEL + "€ por hotel, " + Constantes.IMPUESTO_PISCINA + "€ por piscina y " + Constantes.IMPUESTO_PISTA + "€ por pista de deportes" -> {
                int contador = 0;
                for(Propiedad propiedad : jug.getPropiedades()) {
                    if (propiedad instanceof Solar solar) {
                        int[] numEdificios = solar.getNumEdificios();
                        if (!jug.getEdificios().isEmpty()) {
                            for (int i = 0; i < numEdificios.length; i++) {
                                if (numEdificios[i] != 0) {
                                    Juego.consola.imprimir("Pagas " + formato.format(numEdificios[i] * impuestoInmuebles(i)) + " por tener " + numEdificios[i] + jug.getEdificios().get(0).nombreEdificio(i) + "(s)");
                                    jug.setFortuna(jug.getFortuna() - numEdificios[i] * impuestoInmuebles(i));
                                    jug.getEstadisticas().setPagoTasasEImpuestos(jug.getEstadisticas().getPagoTasasEImpuestos() + numEdificios[i] * impuestoInmuebles(i));
                                }
                            }
                            contador++;
                        }
                    }
                }
                if(contador == 0) Juego.consola.imprimir("TE SALVASTE. No tienes ningún edificio edificado");
            }
            case "¡Hora punta de tráfico! Retrocede tres casillas" -> {
                jug.getAvatar().moverseAtras(jug, 3);
                Casilla casilla = jug.getAvatar().moverEnBasico(jug.getPosicion(), jug, jugadores, tablero);
                jug.getAvatar().setCasilla(casilla);
                casilla.tratarCasilla(jug, jugadores, tablero, banca, dados);
            }
        }
    }
}


