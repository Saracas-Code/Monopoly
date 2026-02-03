package com.example.Monopoly.ElementosJuego.casillas;

import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public abstract class Casilla {

    // Crear arraylist de edificios que hay en la casilla (para luego describir la casilla con las propiedades de los edificios
    private final String nombre;
    private final String subrayadoInf;
    private final String color;
    private int vecesJugadorEnCasilla;
    private Jugador propietario;

    // Constructor
    // CASILLAS SUERTE Y COMUNIDAD
    public Casilla(String nombre, String inf, Jugador banca, String color){
        this.nombre = nombre;
        this.subrayadoInf = inf;
        this.propietario = banca;
        vecesJugadorEnCasilla = 0;
        this.color = color;
    }

    // Getters
    public String getNombre(){
        return nombre;
    }
    public String getSubrayadoInf() { return subrayadoInf; }
    public Jugador getPropietario() {
        return propietario;
    }
    public int getVecesJugadorEnCasilla() {
        return vecesJugadorEnCasilla;
    }
    public String getColor(){ return color; }

    // Setters
    public void setPropietario(Jugador propietario){
        this.propietario = propietario;
    }
    //public void setVecesJugadorEnCasilla(int vecesJugadorEnCasilla) { this.vecesJugadorEnCasilla = vecesJugadorEnCasilla; }
    //public void setNombre(String nombre){ this.nombre = nombre; }                                 // Nunca se va a cambiar el nombre de la casilla
    //public void setSubrayadoInf(String subrayadoInf) {this.subrayadoInf = subrayadoInf; }         // Nunca se va a cambiar este atributo

    // Formato para escribir doubles con 2 decimales
    protected DecimalFormat formato = new DecimalFormat("0.00");

    //OTROS MÉTODOS

    public boolean estaAvatar(Jugador jug) {
        return jug.getAvatar().getCasilla().getNombre().equals(nombre);
    }
    public void frecuenciaVisita(){
        vecesJugadorEnCasilla++;
    }
    public String toString(Tablero tablero, ArrayList<Jugador> listaJugadores) {
        return informacionEspecifica(tablero, listaJugadores);
    }
    public abstract String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores);

    // Comprueba si el nombre de la casilla es el nombre de una casilla de cartas, de impuestos, o una casilla de acción especial
    public boolean esCasillaEspecial(String nombreCasilla) {
        Set<String> casillasEspeciales = new HashSet<>(Arrays.asList("Caja", "Suerte", "Cárcel", "IrCarcel", "Salida", "Parking", "Imp1", "Imp2"));
        return casillasEspeciales.contains(nombreCasilla);
    }

    // El jugador no tiene dinero suficiente para realizar el pago y se declara en bancarrota
    public void jugNoPaga (Jugador jug, double deuda) throws NoDineroException{
        throw new NoDineroException("El jugador " + jug.getNombre() + " no tiene dinero suficiente para el pago", jug, deuda);
    }

    // Función para realizar las acciones correspondientes cuando un jugador cae en Casilla destino
    public abstract void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados);

}


