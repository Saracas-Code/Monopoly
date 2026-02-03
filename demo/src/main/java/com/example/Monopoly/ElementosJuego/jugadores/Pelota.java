package com.example.Monopoly.ElementosJuego.jugadores;

import java.util.ArrayList;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;

public final class Pelota extends Avatar{

    public Pelota(int ascii, String nombre, Tablero tablero){
        super(ascii, nombre, "Pelota", tablero);
    }

    @Override
    public void moverEnAvanzado(Jugador jug, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas) {
        if(dados > 4){
            Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " ha obtenido " + dados + " en los dados. Avanzará deteniéndose en los pasos impares mayores a 4");

            moverseEspecial(jug, 5, "avanza", dados, jugadores, tablero, banca, estadisticas);
            if(jug.getEncarcelado())
                return;

            // Movimiento avanzado general
            for(int i=5; i < dados; i+=2) {
                // Caso sacas dados pares mayores que 5 (tienes que hacer las casillas impares + la casilla par de destino)
                if((i+2)>dados) {
                    moverseEspecial(jug, 1, "avanza", dados, jugadores, tablero, banca, estadisticas);
                    if(jug.getEncarcelado())
                        return;
                }
                else {
                    moverseEspecial(jug, 2, "avanza", dados, jugadores, tablero, banca, estadisticas);
                    if(jug.getEncarcelado())
                        return;
                }
            }
            Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " completa su lanzamiento");
        }
        // Si saca dados<4, el avatar se moverá hacia detrás, también parándose en las casillas impares
        else {
            // Siempre se va a tener que parar mínimo en la primera posición al avanzar hacia detrás
            Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " ha obtenido " + dados + " en los dados. Retrocederá deteniéndose en los pasos impares");
            moverseEspecial (jug, 1, "retrocede", dados, jugadores, tablero, banca, estadisticas);
            if(jug.getEncarcelado())
                return;

            switch (dados){
                case 2 -> {
                    moverseEspecial (jug, 1, "retrocede", dados, jugadores, tablero, banca, estadisticas);
                    if(jug.getEncarcelado())
                        return;
                }
                case 3, 4 -> {
                    moverseEspecial (jug, 2, "retrocede", dados, jugadores, tablero, banca, estadisticas);
                    if(jug.getEncarcelado())
                        return;
                    if (dados == 4) {
                        moverseEspecial(jug, 1, "retrocede", dados, jugadores, tablero, banca, estadisticas);
                        if (jug.getEncarcelado())
                            return;
                    }
                }
                default -> {
                }
            }
            // Si saca 2, se para a mayores en la siguiente
            // Si saca 3, pasa una casilla y realiza la acción de la siguiente, y si saca 4 tiene que realizar a mayores la acción de la siguiente casilla
            //Por si poñemos dados trucados;
            Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " completa su lanzamiento");
        }
    }

    @Override
    public void moverseEspecial(Jugador jug, int casillasRecorridas, String sentido, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas){
        Casilla origen = tablero.getArrayCasillas().get(jug.getPosicion());
        Casilla destino;

        if(sentido.equals("retrocede")){
            moverseAtras(jug, casillasRecorridas);
            destino = moverEnBasico(jug.getPosicion(), jug, jugadores, tablero);
        } else
            destino = moverEnBasico(jug.getPosicion() + casillasRecorridas, jug, jugadores, tablero);

        jug.getAvatar().setCasilla(destino);
        Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " "  + sentido + " otras " + casillasRecorridas + " posicion(es), desde " + origen.getNombre() + " hasta " + jug.getAvatar().getCasilla().getNombre());
        destino.tratarCasilla(jug, jugadores, tablero, banca, dados);

        if(destino instanceof Propiedad && destino.getPropietario().getNombre().equals("BANCA")){

            Propiedad propiedad = (Propiedad) destino;
            String respuesta = "";

            do {
                Juego.consola.imprimir("Deseas comprar esta casilla? (si/no)  ");
                respuesta = Juego.consola.leer("");
            } while(!respuesta.equals("si") && !respuesta.equals("no"));
            if (respuesta.equals("si")){
                propiedad.comprar(jug, tablero, estadisticas, propiedad);
            }
        }
    }
}


