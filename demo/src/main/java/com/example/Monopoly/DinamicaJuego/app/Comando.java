package com.example.Monopoly.DinamicaJuego.app;

import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.DinamicaJuego.io.ConsolaNormal;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;

/**
 * Contrato de comandos del juego. Define las ordenes que la consola puede ejecutar.
 */
public interface Comando {

    // Órdenes sobre el control del juego
    /**
     * Crea un jugador a partir de los parametros del comando.
     * @param parts tokens del comando
     */
    void ordenCrear(String[] parts);
    /**
     * Muestra los datos del jugador con el turno actual.
     */
    void ordenJugador();
    /**
     * Finaliza el turno del jugador actual.
     */
    void ordenAcabarTurno();
    /**
     * Intenta salir de la carcel segun reglas de juego.
     * @throws NoDineroException si no puede pagar la salida
     */
    void ordenSalirCarcel() throws NoDineroException;
    /**
     * Lanza dados (manual o aleatorio) y aplica el movimiento.
     * @param dadoManual valor forzado (0 para aleatorio)
     * @param consola consola para imprimir mensajes
     */
    void ordenLanzarDados(int dadoManual, ConsolaNormal consola);
    /**
     * Declara en bancarrota al jugador actual.
     */
    void ordenBancarrota();
    /**
     * Cambia el modo de movimiento del avatar si procede.
     */
    void ordenCambiarModo();
    /**
     * Imprime el tablero con jugadores y avatares.
     * @param listaJugadores jugadores en partida
     * @param tablero tablero a mostrar
     */
    void ordenVerTablero(ArrayList<Jugador> listaJugadores, Tablero tablero);

    // Órdenes de descripción
    /**
     * Describe un avatar por su identificador.
     * @param ID letra/ID del avatar
     */
    void ordenDescribirAvatar(char ID);
    /**
     * Describe un jugador por su nombre.
     * @param nombre nombre del jugador
     */
    void ordenDescribirJugador(String nombre);
    /**
     * Describe una casilla por su nombre.
     * @param nombreCasilla nombre de la casilla
     */
    void ordenDescribirCasilla(String nombreCasilla);

    // Órdenes de listado
    /**
     * Lista todos los avatares de la partida.
     */
    void ordenListarAvatares();
    /**
     * Lista todos los jugadores de la partida.
     */
    void ordenListarJugadores();
    /**
     * Lista propiedades en venta.
     */
    void ordenListarEnventa();
    /**
     * Lista edificios construidos.
     */
    void ordenListarEdificios();
    /**
     * Lista edificios de un grupo de color concreto.
     * @param grupo nombre del grupo
     */
    void ordenListarEdificiosGrupo(String grupo);

    // Órdenes sobre casillas
    /**
     * Compra una propiedad por nombre.
     * @param parts nombre de la casilla
     */
    void ordenComprarPropiedad(String  parts);

    //Órdenes de Edificios
    /**
     * Construye un edificio del tipo indicado.
     * @param tipoEdificio tipo de edificio
     */
    void ordenEdificar(String tipoEdificio);
    /**
     * Vende edificios segun parametros del comando.
     * @param parts tokens del comando
     */
    void ordenVenderEdificios(String parts[]);

    // Órdenes de hipotecas
    /**
     * Hipoteca una casilla.
     * @param nomCasilla nombre de la casilla
     */
    void ordenHipotecar(String nomCasilla);
    /**
     * Deshipoteca una casilla.
     * @param nomCasilla nombre de la casilla
     */
    void ordenDeshipotecar(String nomCasilla);

    // Órdenes de estadísticas
    /**
     * Muestra estadisticas globales.
     */
    void ordenEstadisticas();
    /**
     * Muestra estadisticas de un jugador concreto.
     * @param nombreJug nombre del jugador
     */
    void ordenEstadisticasJug(String nombreJug);

}


