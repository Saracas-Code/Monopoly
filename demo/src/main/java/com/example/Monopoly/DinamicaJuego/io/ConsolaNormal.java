package com.example.Monopoly.DinamicaJuego.io;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * Implementacion de consola basada en System.in / System.out.
 */
public final class ConsolaNormal implements Consola{

    private Scanner sn;
    private static final int MIN_BOX_WIDTH = 50;
    private static final int MAX_BOX_WIDTH = 90;
    private static final int SCREEN_WIDTH = 80;
    private static final String ANSI_RESET = "\u001B[0m";
    private static final String ANSI_CYAN = "\u001B[36m";

    // Constructor
    /**
     * Crea una consola normal. Requiere abrir el scanner con {@link #abrirConsola()}.
     */
    public ConsolaNormal(){}

    // Forzamos el trato del esc�ner con estas dos funciones
    /**
     * Inicializa el scanner de entrada.
     */
    public void abrirConsola() {
        sn = new Scanner(System.in);
    }

    /**
     * Cierra el scanner de entrada.
     */
    public void cerrarConsola() {
        sn.close();
    }

    // M�todos definidos en la interface
    @Override
    /**
     * Imprime un mensaje en consola.
     * @param mensaje texto a mostrar
     */
    public void imprimir(String mensaje) {
        System.out.println(mensaje);
    }

    /**
     * Imprime el mensaje de bienvenida y ayuda basica.
     */
    public void imprimirBienvenida() {
        List<String> lines = new ArrayList<>();

        lines.add("[ Como empezar ]");
        lines.add("crear jugador <nombre> <avatar>");
        lines.add("avatar: Pelota | Esfinge | Coche | Sombrero");
        lines.add("jugador");
        lines.add("ver tablero");
        lines.add("");
        lines.add("[ Turno ]");
        lines.add("lanzar dados [n]");
        lines.add("acabar turno");
        lines.add("salir carcel");
        lines.add("");
        lines.add("[ Informacion ]");
        lines.add("listar jugadores | avatares");
        lines.add("describir <casilla>");
        lines.add("describir jugador <nombre>");
        lines.add("describir avatar <letra>");
        lines.add("");
        lines.add("[ Administracion / salida ]");
        lines.add("cambiar modo");
        lines.add("estadisticas [<jugador>]");
        lines.add("bancarrota");
        lines.add("fin");
        lines.add("");
        lines.add("[ Propiedades / edificios ]");
        lines.add("comprar <casilla>");
        lines.add("edificar <casa|hotel|piscina|pista>");
        lines.add("vender <tipoEdificio> <solar> <num>");
        lines.add("hipotecar <casilla>");
        lines.add("deshipotecar <casilla>");
        lines.add("listar enventa");
        lines.add("listar edificios [<grupo>]");
        lines.add("");
        lines.add("[ Tratos ]");
        lines.add("tratos");
        lines.add("trato <jugador>: cambiar (...)");
        lines.add("aceptar <IDtrato>");
        lines.add("eliminar <IDtrato>");
        lines.add("");
        lines.add("[ Ejemplo rapido de partida ]");
        lines.add("crear jugador sara Coche");
        lines.add("crear jugador laura Sombrero");
        lines.add("ver tablero");
        lines.add("lanzar dados");
        lines.add("comprar <casilla> (si cae en una comprable)");
        lines.add("acabar turno");
        lines.add("");
        lines.add("Tip: comandos en minusculas. Algunos requieren estar en tu turno y no estar en bancarrota.");

        printBox("BIENVENIDO/A AL MONOPOLY !!", lines);
    }

    @Override
    /**
     * Lee una linea de texto desde consola.
     * @param descripcion prompt a mostrar
     * @return linea leida
     */
    public String leer(String descripcion) {
        System.out.print(descripcion);
        return sn.nextLine();
    }
    /**
     * Lee un numero entero desde consola.
     * @return numero leido
     */
    public int leer() {
        int numero = sn.nextInt();
        sn.nextLine(); // Es para que no de error cuando luego queramos leer otra l�nea
        return numero;
    }

    // M�todo de impresi�n a mayores, para imprimir con formato
    /**
     * Imprime un mensaje con formato usando System.out.format.
     * @param mensaje formato a imprimir
     */
    public void imprimir_formato(String mensaje) { System.out.format(mensaje); }

    private void printBox(String title, List<String> lines) {
        int maxLen = title != null ? title.length() + 2 : 0;
        for (String line : lines) {
            if (line != null && line.length() > maxLen) {
                maxLen = line.length();
            }
        }

        int width = Math.max(MIN_BOX_WIDTH, Math.min(MAX_BOX_WIDTH, maxLen));
        String border = "+" + "-".repeat(width + 2) + "+";
        String indent = " ".repeat(Math.max(0, (SCREEN_WIDTH - (width + 4)) / 2));

        imprimir(indent + border);
        imprimir(indent + "| " + padRight(title == null ? "" : title, width) + " |");
        imprimir(indent + border);

        for (String line : lines) {
            String safe = line == null ? "" : line;
            String padded = padRight(safe, width);
            if (isSectionHeader(safe)) {
                padded = ANSI_CYAN + padded + ANSI_RESET;
            }
            imprimir(indent + "| " + padded + " |");
        }

        imprimir(indent + border);
    }

    private String padRight(String s, int width) {
        String cropped = crop(s, width);
        return String.format("%-" + width + "s", cropped);
    }

    private String crop(String s, int width) {
        if (s == null) return "";
        if (s.length() <= width) return s;
        if (width <= 3) return s.substring(0, width);
        return s.substring(0, width - 3) + "...";
    }

    private boolean isSectionHeader(String s) {
        String trimmed = s == null ? "" : s.trim();
        return trimmed.startsWith("[") && trimmed.endsWith("]");
    }
}
