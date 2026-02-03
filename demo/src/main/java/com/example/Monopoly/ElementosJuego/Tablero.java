package com.example.Monopoly.ElementosJuego;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.casillas.AccionCajaComunidad;
import com.example.Monopoly.ElementosJuego.casillas.AccionSuerte;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.casillas.Especial;
import com.example.Monopoly.ElementosJuego.casillas.Impuesto;
import com.example.Monopoly.ElementosJuego.jugadores.Avatar;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.propiedades.Servicio;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import com.example.Monopoly.ElementosJuego.propiedades.Transporte;
import com.example.Monopoly.ElementosJuego.util.Constantes;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Representa el tablero de Monopoly: crea casillas, agrupa propiedades
 * y ofrece utilidades de consulta e impresion en consola.
 */
public final class Tablero {

    private final ArrayList<Casilla> casillas;
    private final ArrayList<Propiedad> propiedades;
    private final ArrayList<Solar> solares;
    private final ArrayList<String> coloresGrupo;
    private final Grupo grupo;

    /**
     * Construye el tablero completo con sus 40 casillas, calcula precios base y
     * organiza propiedades, solares y grupos.
     * @param banca jugador que actua como banca (duenio inicial de las casillas)
     */
    public Tablero(Jugador banca) {

        casillas = new ArrayList<>(40);
        coloresGrupo = new ArrayList<>(8);
        propiedades = new ArrayList<>();
        solares = new ArrayList<>();
        grupo = new Grupo(banca);

        coloresGrupo.add("Negro"); coloresGrupo.add("Cyan");
        coloresGrupo.add("Rosa"); coloresGrupo.add("Amarillo");
        coloresGrupo.add("Rojo"); coloresGrupo.add("Violeta");
        coloresGrupo.add("Verde"); coloresGrupo.add("Azul");

        double a = 200000;

        double salario = (a * (23.8576907)) / 22; // 1+1.3+1.3^2+1.3^3+1.3^4+1.3^5+1.3^6+1.3^7 = 23.8576907
        double factorServicio = salario/200;
        double operacionDeTransporte = salario;

        casillas.add(new Especial("Salida", salario, Constantes.ANSI_INF, banca));
        casillas.add(new Solar("Pontepedriña", Constantes.ANSI_BLACK, a / 2, "Negro", Constantes.ANSI_INF, banca)); // Grupo negro
        casillas.add(new AccionCajaComunidad ( "Caja", Constantes.ANSI_INF, banca));
        casillas.add(new Solar("Ensanche", Constantes.ANSI_BLACK, a / 2, "Negro", Constantes.ANSI_INF, banca)); // Grupo negro
        casillas.add(new Impuesto("Imp1", salario / 2, Constantes.ANSI_INF, banca)); // Grupo negro
        casillas.add(new Transporte("Monbus", salario, Constantes.ANSI_INF, banca, operacionDeTransporte));

        a *= 1.3;
        casillas.add(new Solar("CampusSur", Constantes.ANSI_CYAN, a / 3, "Cyan", Constantes.ANSI_INF, banca)); // Grupo azul
        casillas.add(new AccionSuerte("Suerte", Constantes.ANSI_INF, banca));
        casillas.add(new Solar("SantaMarta", Constantes.ANSI_CYAN, a / 3, "Cyan", Constantes.ANSI_INF, banca)); // Grupo azul
        casillas.add(new Solar("Conxo", Constantes.ANSI_CYAN, a / 3, "Cyan", Constantes.ANSI_INF, banca)); // Grupo azul
        casillas.add(new Especial("Cárcel", 0.25*salario, Constantes.ANSI_INF, banca));

        a *= 1.3;
        casillas.add(new Solar("SanLázaro", Constantes.ANSI_PINK, a / 3, "Rosa", Constantes.ANSI_INF, banca)); // Grupo rosa
        casillas.add(new Servicio("Gadis", (salario * 0.75), Constantes.ANSI_INF, banca, factorServicio));
        casillas.add(new Solar("Fontiñas", Constantes.ANSI_PINK, a / 3, "Rosa", Constantes.ANSI_INF, banca)); // Grupo rosa
        casillas.add(new Solar("Gaiás", Constantes.ANSI_PINK, a / 3, "Rosa", Constantes.ANSI_INF, banca)); // Grupo rosa
        casillas.add(new Transporte("Renfe", salario, Constantes.ANSI_INF, banca, operacionDeTransporte));

        a *= 1.3;
        casillas.add(new Solar("Castiñeiriño", Constantes.ANSI_YELLOW, a / 3, "Amarillo", Constantes.ANSI_INF, banca)); // Grupo amarillo
        casillas.add(new AccionCajaComunidad("Comunidad", Constantes.ANSI_INF, banca));
        casillas.add(new Solar("OsTilos", Constantes.ANSI_YELLOW, a / 3, "Amarillo", Constantes.ANSI_INF, banca)); // Grupo amarillo
        casillas.add(new Solar("PlazaRoja", Constantes.ANSI_YELLOW, a / 3, "Amarillo", Constantes.ANSI_INF, banca)); // Grupo amarillo
        casillas.add(new Especial("Parking", 0, Constantes.ANSI_INF, banca));

        a *= 1.3;
        casillas.add(new Solar("PlazaVigo", Constantes.ANSI_RED, a / 3, "Rojo", Constantes.ANSI_INF, banca)); // Grupo rojo
        casillas.add(new AccionSuerte("Suerte", Constantes.ANSI_INF, banca));
        casillas.add(new Solar("PlazaGalicia", Constantes.ANSI_RED, a / 3, "Rojo", Constantes.ANSI_INF, banca)); // Grupo rojo
        casillas.add(new Solar("Alameda", Constantes.ANSI_RED, a / 3, "Rojo", Constantes.ANSI_INF, banca)); // Grupo rojo
        casillas.add(new Transporte("Taxi", salario, Constantes.ANSI_INF, banca, operacionDeTransporte));

        a *= 1.3;
        casillas.add(new Solar("Romaño", Constantes.ANSI_PURPLE, a / 3, "Violeta", Constantes.ANSI_INF, banca)); // Grupo violeta
        casillas.add(new Solar("VistaAlegre", Constantes.ANSI_PURPLE, a / 3, "Violeta", Constantes.ANSI_INF, banca)); // Grupo violeta
        casillas.add(new Servicio("Domino's", (salario * 0.75), Constantes.ANSI_INF, banca, factorServicio));
        casillas.add(new Solar("Galeras", Constantes.ANSI_PURPLE, a / 3, "Violeta", Constantes.ANSI_INF, banca)); // Grupo violeta
        casillas.add(new Especial("IrCarcel", 0, Constantes.ANSI_INF, banca));

        a *= 1.3;
        casillas.add(new Solar("Vite", Constantes.ANSI_GREEN, a / 3, "Verde", Constantes.ANSI_INF, banca)); // Grupo verde
        casillas.add(new Solar("SanCaetano", Constantes.ANSI_GREEN, a / 3, "Verde", Constantes.ANSI_INF, banca)); // Grupo verde
        casillas.add(new AccionCajaComunidad("Caja", Constantes.ANSI_INF, banca));
        casillas.add(new Solar("OsBasquiños", Constantes.ANSI_GREEN, a / 3, "Verde", Constantes.ANSI_INF, banca)); // Grupo verde
        casillas.add(new Transporte("Aeropuerto", salario, Constantes.ANSI_INF, banca, operacionDeTransporte));
        casillas.add(new AccionSuerte("Suerte", Constantes.ANSI_INF, banca));

        a *= 1.3;
        casillas.add(new Solar("RúaFranco", Constantes.ANSI_BLUE, a / 2, "Azul", Constantes.ANSI_INF, banca)); // Grupo añil
        casillas.add(new Impuesto("Imp2", salario, Constantes.ANSI_INF, banca));
        casillas.add(new Solar("Obradoiro", Constantes.ANSI_BLUE, a / 2, "Azul", Constantes.ANSI_INF, banca)); // Grupo añil

        for(Casilla casilla : casillas){
            if(casilla instanceof Propiedad propiedad) {
                propiedades.add(propiedad);
            }
        }

        for(Propiedad propiedad : propiedades){
            if(propiedad instanceof Solar solar) {
                solares.add(solar);
                grupo.anhadirGrupo(solar);
            }
        }
    }

    //Getters
    /**
     * @return lista completa de casillas del tablero (tamano 40)
     */
    public ArrayList<Casilla> getArrayCasillas() {
        return casillas;
    }
    /**
     * @return lista de propiedades (subconjunto de casillas)
     */
    public ArrayList<Propiedad> getArrayPropiedades() {
        return propiedades;
    }
    /**
     * @return lista de solares (subconjunto de propiedades)
     */
    public ArrayList<Solar> getArraySolares() {
        return solares;
    }
    /**
     * @return gestor de grupos de solares por color
     */
    public Grupo getGrupo() { return grupo; }

    /**
     * Devuelve la casilla en la posicion indicada.
     * @param posicion indice de la casilla en el tablero
     * @return casilla en la posicion
     */
    public Casilla getCasilla(int posicion) {
        return casillas.get(posicion);
    }

    /**
     * Busca una casilla por nombre exacto.
     * @param nombre nombre de la casilla
     * @return casilla encontrada o null si no existe
     */
    public Casilla getCasilla(String nombre) {
        for (Casilla casilla : casillas) {
            if (casilla.getNombre().equals(nombre)) {
                return casilla;
            }
        }
        return null; // Si no la encuetra, devuelve la ultima casilla
    }

    /**
     * Busca una propiedad por nombre exacto.
     * @param buscarpropiedad nombre de la propiedad
     * @return propiedad encontrada o null si no existe
     */
    public Propiedad obtenerPropiedad (String buscarpropiedad) {
        for(Propiedad propiedad : propiedades){
            if(propiedad.getNombre().equals(buscarpropiedad)){
                return propiedad;
            }
        }
        return null;
    }

    /**
     * @return lista de colores de los grupos de solares
     */
    public ArrayList<String> getColoresGrupo() {
        return coloresGrupo;
    }

    // OTROS MÉTODOS
    /**
     * Imprime el tablero en consola con formato rectangular 11x11 y avatares.
     * @param listaJugadores jugadores para indexar y mostrar avatares
     */
    public void Imprimir(ArrayList<Jugador> listaJugadores) {
        final int W = 16; // ancho de contenido por casilla (ajústalo)

        Casilla[][] g = construirGrid();
        Map<Casilla, List<Avatar>> avIndex = indexarAvataresPorCasilla(listaJugadores);

        // Anchos:
        // Una fila completa (11 casillas) ocupa: 11*W + 12 barras verticales
        final int totalWidth = 11 * W + 12;

        // En filas laterales imprimimos: |(W)| + GAP + |(W)|
        // GAP = totalWidth - 2*(W+2)
        final int GAP = totalWidth - 2 * (W + 2);
        final String gap = " ".repeat(GAP);

        // Líneas horizontales
        final String h = "-".repeat(W);

        // Borde superior/inferior completo (11 casillas)
        String fullBorder = "+" + String.join("+", java.util.Collections.nCopies(11, h)) + "+";

        // Separador para filas laterales: solo caja izquierda y caja derecha
        // +-----+    (hueco)    +-----+
        String sideBorder = "+" + h + "+" + gap + "+" + h + "+";

        // Render de texto (solo color, sin subrayado)
        java.util.function.Function<Casilla, String> cellText = (Casilla c) -> {
            if (c == null) return " ".repeat(W);
            String txt = imprimirCasilla(c, avIndex);
            txt = ajustarAncho(txt, W); // o centrado si quieres

            if (c.getColor() != null) {
                return c.getColor() + txt + Constantes.ANSI_RESET;
            }
            return txt;
        };

        // ---- TOP ROW ----
        Juego.consola.imprimir(fullBorder);

        StringBuilder top = new StringBuilder();
        top.append("|");
        for (int col = 0; col < 11; col++) {
            top.append(cellText.apply(g[0][col])).append("|");
        }
        Juego.consola.imprimir(top.toString());

        // Línea bajo la fila superior (completa)
        Juego.consola.imprimir(fullBorder);

        // ---- SIDE ROWS (1..9) ----
        for (int fila = 1; fila <= 9; fila++) {
            // Contenido: caja izq + hueco + caja der
            String line =
                    "|" + cellText.apply(g[fila][0]) + "|" +
                    gap +
                    "|" + cellText.apply(g[fila][10]) + "|";
            Juego.consola.imprimir(line);

            // En la última fila lateral, conecta con el borde completo
            if (fila < 9) {
                Juego.consola.imprimir(sideBorder);
            } else {
                Juego.consola.imprimir(fullBorder);
            }
            
        }

        // ---- BOTTOM ROW ----

        StringBuilder bottom = new StringBuilder();
        bottom.append("|");
        for (int col = 0; col < 11; col++) {
            bottom.append(cellText.apply(g[10][col])).append("|");
        }
        Juego.consola.imprimir(bottom.toString());

        Juego.consola.imprimir(fullBorder);
    }

    /* ===== helpers ===== */

    /**
     * Construye la matriz 11x11 para representar el tablero con hueco central.
     * @return matriz con casillas ubicadas en bordes
     */
    private Casilla[][] construirGrid() {
        Casilla[][] g = new Casilla[11][11];

        // fila superior: col 0..10 -> casillas 20..30
        for (int col = 0; col < 11; col++) g[0][col] = casillas.get(20 + col);

        // columna derecha: fila 1..9 -> casillas 31..39
        for (int fila = 1; fila <= 9; fila++) g[fila][10] = casillas.get(30 + fila);

        // fila inferior: col 10..0 -> casillas 0..10 (en orden inverso)
        for (int col = 0; col < 11; col++) g[10][10 - col] = casillas.get(col);

        // columna izquierda: fila 9..1 -> casillas 11..19
        for (int fila = 1; fila <= 9; fila++) g[10 - fila][0] = casillas.get(10 + fila);

        return g;
    }


    /**
     * Indexa avatares por casilla para imprimirlos junto a su nombre.
     * @param jugadores lista de jugadores
     * @return mapa casilla -> avatares presentes
     */
    private static Map<Casilla, List<Avatar>> indexarAvataresPorCasilla(List<Jugador> jugadores) {
        Map<Casilla, List<Avatar>> map = new HashMap<>();
        for (Jugador j : jugadores) {
            Casilla c = j.getAvatar().getCasilla();
            map.computeIfAbsent(c, k -> new ArrayList<>()).add(j.getAvatar());
        }
        return map;
    }

    /**
     * Genera el texto base de una casilla con avatares presentes.
     * @param casilla casilla a imprimir
     * @param avIndex indice de avatares por casilla
     * @return texto con nombre y avatares
     */
    private String imprimirCasilla(Casilla casilla, Map<Casilla, List<Avatar>> avIndex) {
        StringBuilder sb = new StringBuilder();
        sb.append(casilla.getNombre());

        List<Avatar> avs = avIndex.get(casilla);
        if (avs != null && !avs.isEmpty()) {
            sb.append(" & ");
            for (Avatar a : avs) sb.append((char) a.getID()).append(' ');
        }
        return sb.toString().trim();
    }

    /**
     * Ajusta el texto a un ancho fijo, truncando con puntos si es necesario.
     * @param s texto original
     * @param width ancho fijo
     * @return texto ajustado al ancho
     */
    private static String ajustarAncho(String s, int width) {
        if (s.length() > width) return s.substring(0, Math.max(0, width - 1)) + "…";
        return String.format("%-" + width + "s", s);
    }

}


