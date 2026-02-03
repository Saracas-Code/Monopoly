package com.example.Monopoly.DinamicaJuego.app;

//Proyecto realizado por LAURA ANTELO, SARA CASTRO Y DIEGO CRISTÓBAL

/**
 * Punto de entrada de la aplicacion.
 */
public class Main {
    /**
     * Inicializa la partida y procesa comandos de consola.
     * @param args argumentos de linea de comandos (no usados)
     */
    public static void main(String[] args) {

        Juego juego = new Juego();
        String orden = "";

        Juego.consola.abrirConsola();
        Juego.consola.imprimirBienvenida();

        while (!orden.equals("fin")) {

            orden = Juego.consola.leer("$> ");
            String[] parts = orden.split(" ");
            try {
                juego.Comando(parts);
            } catch (IllegalArgumentException illegalArgumentException) {
                Juego.consola.imprimir(illegalArgumentException.getMessage());
            }
        }
        Juego.consola.cerrarConsola();
    }
}


