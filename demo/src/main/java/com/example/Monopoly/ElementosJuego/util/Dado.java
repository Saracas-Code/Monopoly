package com.example.Monopoly.ElementosJuego.util;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Random;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.casillas.Especial;
import com.example.Monopoly.ElementosJuego.jugadores.Coche;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.jugadores.Pelota;

public final class Dado {

    private int dado1, dado2;

    //Constructor
    public Dado(){
        dado1 = 0;
        dado2 = 0;
    }

    //Getters
    //public int getDado1(){return dado1;}      //Hacemos todo en dado, por lo que no necesitamos los getters
    //public int getDado2(){return dado2;}

    //Setters                          -> Los dados deben ser aleatorios, NUNCA se establecerá manualmente el valor de los dados
    //public void setDado1(int dado) { dado1 = dado; }
    //public void setDado2(int dado) { dado2 = dado; }

    //OTROS MÉTODOS
    private int LanzarDados(){

        Random random = new Random();

        dado1 = random.nextInt(6) + 1;   //Por defecto genera entre el [0,5]
        dado2 = random.nextInt(6) + 1;

        return(dado1+dado2);
    }

    // Formato para escribir doubles con 2 decimales
    DecimalFormat formato = new DecimalFormat("0.00");

    public boolean LanzarDados(Jugador jug, Tablero tablero, Jugador banca, int dadoManual, ArrayList<Jugador> jugadores, Estadisticas estadisticas) {

        //Lanzamiento de dados
        Casilla origen = jug.getAvatar().getCasilla();
        int numDados;
        if (dadoManual == 0)
            numDados = LanzarDados();
        else
            numDados = dadoManual;

        //El jugador ha sacado dobles 3 veces y debe ir a la cárcel. NO puede tirar
        if (jug.getContadorLanzamientos() == 2 && dado1 == dado2 && !jug.getAvatar().getModo()){
            Juego.consola.imprimir("Ha sacado dobles 3 veces\n¡A la cárcel!");
            jug.getAvatar().setCasilla(tablero.getCasilla(10));
            jug.setEncarcelado(true);
            jug.setContadorLanzamientos(1);
            jug.setTurnosCarcel(0);
            jug.setDobles(false);
            jug.getEstadisticas().setVecesEnLaCarcel();
            return false;
        }

        // El jugador está en la cárcel pero puede tirar. Sale y NO vuelve a tirar
        if(jug.getEncarcelado()) {
            Especial salida = (Especial) tablero.getCasilla(0);
            if (jug.getAvatar().getCasilla().getNombre().equals("Cárcel") && dado1 == dado2) {
                Juego.consola.imprimir("¡Qué suerte! Has sacado dobles y has podido salir de la cárcel");
                jug.setContadorLanzamientos(jug.getContadorLanzamientos() + 1);
                jug.setTurnosCarcel(0);
                jug.setEncarcelado(false);
                jug.setDobles(false);
                return false;
            }
            //El jugador está en la cárcel y ya NO puede tirar más.
            else if (jug.getAvatar().getCasilla().getNombre().equals("Cárcel") && jug.getTurnosCarcel() == 3) {
                Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " está en la cárcel y solo puede salir pagando la cantidad establecida");
                double fianza = 0.25 * salida.getDineroEspecial(); // Paga un cuarto del salario
                if((jug.getFortuna() - fianza) < 0) {
                    try {
                        jug.getAvatar().getCasilla().jugNoPaga(jug, fianza);
                    } catch (NoDineroException noDineroException) {
                        Juego.consola.imprimir(noDineroException.getMessage());
                    }
                    return false;
                }
                else {
                    jug.setFortuna(jug.getFortuna() - fianza);
                    banca.setFortuna(banca.getFortuna() + fianza);
                    Juego.consola.imprimir("Se han pagado " + formato.format(fianza) + "€ de fianza");
                    jug.setTurnosCarcel(0);
                    jug.setEncarcelado(false);
                    jug.setDobles(false);
                    return false;
                }
            }
            // El jugador está en la cárcel pero puede tirar. NO sale
            else if (jug.getAvatar().getCasilla().getNombre().equals("Cárcel")) {
                Juego.consola.imprimir("No has sacado dobles. Debes permanecer en la cárcel");
                jug.setTurnosCarcel(jug.getTurnosCarcel() + 1);
                jug.setContadorLanzamientos(jug.getContadorLanzamientos() + 1);
                jug.setDobles(false);
                return false;
            }
        }

        if (dado1 != dado2)
            jug.setDobles(false);

        if(!jug.getAvatar().getModo()) {
            Casilla destino = jug.getAvatar().moverEnBasico(jug.getPosicion() + numDados, jug, jugadores, tablero);
            jug.getAvatar().setCasilla(destino);

            Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " avanza " + numDados + " posiciones, desde " + origen.getNombre() + " hasta " + jug.getAvatar().getCasilla().getNombre());

            destino.tratarCasilla(jug, jugadores, tablero, banca, numDados);

        }
        else{           //MOVIMIENTO AVANZADO
            jug.getAvatar().moverEnAvanzado(jug, numDados, jugadores, tablero, banca, estadisticas);


            /* - Si en el 4º lanzamiento de coche, sale dobles, puede volver a tirar, pero en modo normal
            *  - Si el lanzamiento de Pelota es dobles, puede volver a tirar, pero en modo normal*/
            if ((jug.getAvatar() instanceof Coche && jug.getContadorLanzamientos() == 4 && jug.getDobles()) ||
                    (jug.getAvatar() instanceof Pelota && jug.getDobles()))
                jug.getAvatar().setModo(false);
        }

        jug.setContadorLanzamientos(jug.getContadorLanzamientos() + 1);
        jug.setContadorLanzamientosTotales(jug.getContadorLanzamientosTotales() + 1);
        
        //No sale dobles
        return jug.getDobles();
    }

}


