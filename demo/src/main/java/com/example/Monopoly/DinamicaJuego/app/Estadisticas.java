package com.example.Monopoly.DinamicaJuego.app;

import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import java.util.ArrayList;

/**
 * Gestiona estadisticas de jugador y de partida.
 */
public final class Estadisticas {

    // Estadisticas de un jugador
    private double dineroInvertido; // No tenemos en cuenta la venta de edificios o propiedades, ya que se habla solo de dinero INVERTIDO
    private double pagoTasasEImpuestos;
    private double pagoDeAlquileres;
    private double cobroDeAlquileres;
    private double pasarPorCasillaDeSalida;
    private double premiosInversionesOBote;
    int vecesEnLaCarcel;

    // Estadísticas de la partida
    private Casilla casillaMasRentable;
    private String grupoMasRentable;
    private Casilla casillaMasFrecuentada;
    private Jugador jugadorMasVueltas;
    private Jugador jugadorMasVecesDados;
    private Jugador jugadorEnCabeza;

    // Constructor Estadísticas
    /**
     * Inicializa todas las estadisticas a cero o null.
     */
    public Estadisticas() {

        // Estadisticas de un jugador
        dineroInvertido = 0;
        pagoTasasEImpuestos = 0;
        pagoDeAlquileres = 0;
        cobroDeAlquileres = 0;
        pasarPorCasillaDeSalida = 0;
        premiosInversionesOBote = 0;
        vecesEnLaCarcel = 0;

        // Estadísticas de la partida
        casillaMasRentable = null;
        grupoMasRentable = null;
        casillaMasFrecuentada = null;
        jugadorMasVueltas = null;
        jugadorMasVecesDados = null;
        jugadorEnCabeza = null;
    }

    // Getters
    // Estadisticas de un jugador
    /**
     * @return dinero total invertido por el jugador
     */
    public double getDineroInvertido(){
        return dineroInvertido;
    }
    /**
     * @return total pagado en tasas e impuestos
     */
    public double getPagoTasasEImpuestos() {
        return pagoTasasEImpuestos;
    }
    /**
     * @return total pagado en alquileres
     */
    public double getPagoDeAlquileres() { return pagoDeAlquileres; }
    /**
     * @return total cobrado en alquileres
     */
    public double getCobroDeAlquileres() { return cobroDeAlquileres; }
    /**
     * @return dinero acumulado por pasar por salida
     */
    public double getPasarPorCasillaDeSalida() {
        return pasarPorCasillaDeSalida;
    }
    /**
     * @return dinero ganado por premios o bote
     */
    public double getPremiosInversionesOBote() {
        return premiosInversionesOBote;
    }
    /**
     * @return numero de veces en la carcel
     */
    public int getVecesEnLaCarcel() {
        return vecesEnLaCarcel;
    }

    // Estadísticas de la partida
    /**
     * @return casilla con mayor rentabilidad
     */
    public Casilla getCasillaMasRentable() {
        return casillaMasRentable;
    }
    /**
     * @return nombre del grupo mas rentable
     */
    public String getGrupoMasRentable() {
        return grupoMasRentable;
    }
    /**
     * @return casilla mas frecuentada
     */
    public Casilla getCasillaMasFrecuentada(){
        return casillaMasFrecuentada;
    }
    /**
     * @return jugador con mas vueltas completadas
     */
    public Jugador getJugadorMasVueltas() {
        return jugadorMasVueltas;
    }
    /**
     * @return jugador con mayor fortuna total
     */
    public Jugador getJugadorEnCabeza() { return jugadorEnCabeza; }
    /**
     * @return jugador que mas veces tiro los dados
     */
    public Jugador getJugadorMasVecesDados() { return jugadorMasVecesDados; }

    // Setters
    // Estadisticas de un jugador
    /**
     * @param dineroInvertido nuevo total de dinero invertido
     */
    public void setDineroInvertido(double dineroInvertido){
        this.dineroInvertido = dineroInvertido;
    }
    /**
     * @param pagoTasasEImpuestos nuevo total de tasas e impuestos
     */
    public void setPagoTasasEImpuestos(double pagoTasasEImpuestos){
        this.pagoTasasEImpuestos = pagoTasasEImpuestos;
    }
    /**
     * @param pagoDeAlquileres nuevo total de alquileres pagados
     */
    public void setPagoDeAlquileres(double pagoDeAlquileres){
        this.pagoDeAlquileres = pagoDeAlquileres;
    }
    /**
     * @param cobroDeAlquileres nuevo total de alquileres cobrados
     */
    public void setCobroDeAlquileres(double cobroDeAlquileres){ this.cobroDeAlquileres = cobroDeAlquileres; }
    /**
     * @param pasarPorCasillaDeSalida nuevo total por salida
     */
    public void setPasarPorCasillaDeSalida(double pasarPorCasillaDeSalida){this.pasarPorCasillaDeSalida = pasarPorCasillaDeSalida;}
    /**
     * @param premiosInversionesOBote nuevo total de premios/bote
     */
    public void setPremiosInversionesOBote(double premiosInversionesOBote){ this.premiosInversionesOBote = premiosInversionesOBote;}
    /**
     * Incrementa el contador de visitas a la carcel.
     */
    public void setVecesEnLaCarcel() { this.vecesEnLaCarcel++; }

    // Estadísticas de la partida
    /**
     * @param casillaMasRentable casilla con mejor rentabilidad
     */
    public void setCasillaMasRentable(Casilla casillaMasRentable) {
        this.casillaMasRentable = casillaMasRentable;
    }
    /**
     * @param grupoMasRentable grupo mas rentable
     */
    public void setGrupoMasRentable(String grupoMasRentable) {
         this.grupoMasRentable = grupoMasRentable;
    }
    /**
     * @param casillaMasFrecuentada casilla mas visitada
     */
    public void setCasillaMasFrecuentada(Casilla casillaMasFrecuentada) { this.casillaMasFrecuentada = casillaMasFrecuentada;}
    /**
     * @param jugadorMasVueltas jugador con mas vueltas
     */
    public void setJugadorMasVueltas(Jugador jugadorMasVueltas) {
        this.jugadorMasVueltas = jugadorMasVueltas;
    }
    /**
     * @param jugadorEnCabeza jugador con mayor fortuna
     */
    public void setJugadorEnCabeza(Jugador jugadorEnCabeza) { this.jugadorEnCabeza = jugadorEnCabeza; }
    /**
     * @param jugadorMasVecesDados jugador que mas lanzo dados
     */
    public void setJugadorMasVecesDados(Jugador jugadorMasVecesDados) { this.jugadorMasVecesDados = jugadorMasVecesDados; }

    //// FUNCIONES ////
    @Override
    /**
     * Devuelve una representacion textual con las estadisticas globales.
     */
    public String toString() {
        return """
                {
                  casillaMasRentable: %s
                  grupoMasRentable: %s
                  casillaMasFrecuentada: %s
                  jugadorMasVueltas: %s
                  jugadorMasVecesDados: %s
                  jugadorEnCabeza: %s
                }""".formatted(casillaMasRentable.getNombre(), grupoMasRentable, casillaMasFrecuentada.getNombre(), jugadorMasVueltas.getNombre(), jugadorMasVecesDados.getNombre(), jugadorEnCabeza.getNombre());
    }

    /**
     * Calcula el jugador que mas veces lanzo dados.
     * @param listaJug lista de jugadores
     * @return jugador con mayor numero de lanzamientos
     */
    public Jugador calcularJugadorMasVecesDados(ArrayList<Jugador> listaJug) {

        int maximo = listaJug.get(0).getContadorLanzamientosTotales();
        Jugador jug =listaJug.get(0);

        for (int i = 1; i < listaJug.size(); i++) {
            int aux = listaJug.get(i).getContadorLanzamientosTotales();
            if (aux > maximo) {
                jug = listaJug.get(i);
                maximo = aux;
            }

        }

        return jug;
    }

    /**
     * Calcula el jugador con mas vueltas completadas.
     * @param listaJug lista de jugadores
     * @return jugador con mas vueltas
     */
    public Jugador calcularJugadorMasVueltas(ArrayList<Jugador> listaJug) {

        int maximo = listaJug.get(0).getVueltasTotales();
        Jugador jug = listaJug.get(0);

        for (int i = 1; i < listaJug.size(); i++) {
            int aux = listaJug.get(i).getVueltasTotales();
            if (aux > maximo) {
                jug = listaJug.get(i);
                maximo = aux;
            }
        }

        return jug;
    }

    /**
     * Calcula la casilla mas visitada.
     * @param tablero tablero de juego
     * @return casilla mas frecuentada
     */
    public Casilla calcularCasillaMasFrecuentada(Tablero tablero) {

        int maximo = tablero.getArrayCasillas().get(0).getVecesJugadorEnCasilla();
        Casilla casilla = tablero.getArrayCasillas().get(0);

        for (int i = 1; i < tablero.getArrayCasillas().size(); i++) {
            int aux = tablero.getArrayCasillas().get(i).getVecesJugadorEnCasilla();
            if (aux > maximo) {
                casilla = tablero.getArrayCasillas().get(i);
                maximo = aux;
            }
        }

        return casilla;
    }

    /**
     * Calcula el jugador con mayor fortuna total.
     * @param listaJug lista de jugadores
     * @return jugador en cabeza
     */
    public Jugador calcularJugadorEnCabeza(ArrayList<Jugador> listaJug) {

        listaJug.get(0).calcularFortunaTotal();
        double maximo = listaJug.get(0).getFortunaTotal();
        Jugador jug = listaJug.get(0);

       for (int i = 1; i < listaJug.size(); i++) {
           listaJug.get(i).calcularFortunaTotal();
           double aux = listaJug.get(i).getFortunaTotal();
            if (aux > maximo) {
                jug = listaJug.get(i);
                maximo = aux;
            }
        }

        return jug;
    }

    /**
     * Calcula la propiedad con mejor rentabilidad.
     * @param tablero tablero de juego
     * @return propiedad mas rentable
     */
    public Propiedad calcularCasillaMasRentable(Tablero tablero) {

        // Solo consideramos los solares para el cálculo
        Propiedad mejorPropiedad = tablero.getArrayPropiedades().get(0);
        double maximo = mejorPropiedad.getFortunaGanada() - mejorPropiedad.getFortunaInvertida(); // Debemos maximizar este valor

        for (Propiedad propiedad : tablero.getArrayPropiedades()) {
            double aux = propiedad.getFortunaGanada() - propiedad.getFortunaInvertida();
            if (aux > maximo) {
                mejorPropiedad = propiedad;
                maximo = aux;
            }
        }
        return mejorPropiedad;
    }

    /**
     * Calcula el grupo de color mas rentable.
     * @param tablero tablero de juego
     * @return nombre del grupo mas rentable
     */
    public String calcularGrupoMasRentable(Tablero tablero) {

        double[] rentabilidadGrupos;
        double maximo;

        rentabilidadGrupos = new double[8];

        // Calculamos la rentabilidad total de cada grupo y la guardamos en el double array
        for(Solar solar : tablero.getArraySolares()) {
            for (int k = 0; k < tablero.getColoresGrupo().size(); k++) {
                if (solar.getGrupo() != null && solar.getGrupo().equals(tablero.getColoresGrupo().get(k)))
                    rentabilidadGrupos[k] += solar.getFortunaGanada() - solar.getFortunaInvertida();
            }
        }

        // Vemos cuál es el mínimo de las rentabilidades calculadas
        maximo = rentabilidadGrupos[0];
        grupoMasRentable = tablero.getColoresGrupo().get(0);
        for (int i = 1; i < rentabilidadGrupos.length; i++) {
            if(rentabilidadGrupos[i] > maximo) {
                grupoMasRentable = tablero.getColoresGrupo().get(i);
                maximo = rentabilidadGrupos[i];
            }
        }

        // Devolvemos el String del grupo más rentable
        return grupoMasRentable;
    }
}


