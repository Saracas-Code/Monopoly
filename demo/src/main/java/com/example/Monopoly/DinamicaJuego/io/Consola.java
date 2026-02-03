package com.example.Monopoly.DinamicaJuego.io;

/**
 * Abstraccion de entrada/salida para la consola del juego.
 */
public interface Consola {

    /**
     * Imprime un mensaje en salida estandar.
     * @param mensaje texto a mostrar
     */
    void imprimir(String mensaje);
    /**
     * Lee un texto desde entrada estandar mostrando una descripcion previa.
     * @param descripcion prompt o mensaje previo
     * @return linea leida
     */
    String leer(String descripcion);

}


