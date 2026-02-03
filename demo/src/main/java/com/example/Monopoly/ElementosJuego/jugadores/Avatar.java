package com.example.Monopoly.ElementosJuego.jugadores;

import java.text.DecimalFormat;
import java.util.ArrayList;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.casillas.Especial;
import com.example.Monopoly.ElementosJuego.propiedades.Servicio;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import com.example.Monopoly.ElementosJuego.propiedades.Transporte;
import com.example.Monopoly.ElementosJuego.util.Constantes;

public abstract class Avatar {

    private final char ID;
    private Casilla casilla;
    private final String nombre;
    private boolean modo;
    private boolean estuvoAvanzado;
    private boolean volver_tirar;
    private int turnos_sin_tirar;
    private boolean realizar_accion;
    private final int[] veces_casillas;

    //Constructor
    public Avatar(int ascii, String nombre, String tipo, Tablero tablero){
        ID = (char) ascii;
        this.nombre = nombre;
        casilla = tablero.getCasilla(0);
        veces_casillas = new int[40];
        veces_casillas[0] = 1;
        modo = false;                        //TRUE para modo avanzado y FALSE para modo normal
        estuvoAvanzado = false;
        volver_tirar = false;
        realizar_accion = true;             //TRUE puede hacer acciones y FALSE ya no puede
        turnos_sin_tirar = 0;
    }

    // Formato para escribir doubles con 2 decimales
    DecimalFormat formato = new DecimalFormat("0.00");

    //Setters
    public void setCasilla(Casilla casilla) { this.casilla = casilla; }
    public void setVolver_tirar(boolean tirar) { volver_tirar = tirar; }
    public void setModo(boolean modo) { this.modo = modo; }
    public void setRealizar_accion(boolean opcion) { realizar_accion = opcion; }
    public void setTurnos_sin_tirar(int num) { turnos_sin_tirar = num;}
    public void setVeces_casillas(int pos) { veces_casillas[pos] = veces_casillas[pos] +1; }
    public void setEstuvoAvanzado(boolean opcion) { estuvoAvanzado = opcion; }
    //public void setID(char ID) { this.ID = ID; }          //No es posible elegir el ID, por lo que no se podrá modificar
    //public void setNombre(String nombre) { this.nombre = nombre; } //No es posible cambiar el nombre, por lo que no es necesario un set

    //Getters
    public char getID(){
        return ID;
    }
    public Casilla getCasilla(){
        return casilla;
    }
    public int[] getVeces_casillas() { return veces_casillas; }
    //public String getNombre(){return nombre;} // No se utiliza esta función en ninguna clase. Se accede directamente al atributo nombre en el toString de abajo
    public boolean getModo() { return modo; }
    public boolean getVolver_tirar() { return volver_tirar; }
    public int getTurnos_sin_tirar() { return turnos_sin_tirar; }
    public boolean getRealizar_accion() { return realizar_accion; }
    public boolean getEstuvoAvanzado() { return estuvoAvanzado; }

    //OTROS MÉTODOS
    @Override
    public String toString() {
        if(casilla.esCasillaEspecial(casilla.getNombre()) || casilla instanceof Transporte || casilla instanceof Servicio)
            return
                  """
                  {
                      ID: %c
                      Tipo: %s
                      Casilla: %s
                      Jugador: %s
                  }""".formatted(ID, this.getClass().getSimpleName(), casilla.getNombre(), nombre);
        else
            return
                    """
                    {
                        ID: %c
                        Tipo: %s
                        Casilla: %s
                        Jugador: %s
                    }""".formatted(ID, this.getClass().getSimpleName(), casilla.getColor() + casilla.getNombre() + Constantes.ANSI_RESET, nombre);
    }

    public Casilla moverEnBasico(int posicion, Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero){
        int contador = 0;
        ArrayList<Casilla> casillas = tablero.getArrayCasillas();
        Especial salida = (Especial) tablero.getCasilla(0);
        jug.setPosicion(posicion);

        if (jug.getPosicion() >= 40) {
            jug.setVuelta(jug.getVuelta() + 1);
            jug.setVueltasTotales(jug.getVueltasTotales() + 1);
            jug.setPosicion(jug.getPosicion() - 40);
            jug.setFortuna(jug.getFortuna() + salida.getDineroEspecial());
            jug.getEstadisticas().setPasarPorCasillaDeSalida(jug.getEstadisticas().getPasarPorCasillaDeSalida() + salida.getDineroEspecial());
            for (Jugador jugador : jugadores) {
                if (jugador.getVuelta() >= 4)
                    contador++;
                else {
                    Juego.consola.imprimir("""
                            Al jugador %s le faltan %d vueltas para llegar a 4
                            """.formatted(jugador.getNombre(), 4 - jugador.getVuelta()));
                }
            }

            if (contador == jugadores.size()) {
                for (Jugador jugador : jugadores) {
                    jugador.setVuelta(jug.getVuelta() - 4);
                }
                Juego.consola.imprimir("Todos los jugadores han dado 4 vueltas al tablero. AUMENTA EL PRECIO DE LOS SOLARES");

                for (Solar solar : tablero.getArraySolares()) {
                    if (solar.getPropietario().getNombre().equals("BANCA"))
                        solar.setPrecioAct(solar.getPrecioAct() * 1.05);
                }
            }

            Juego.consola.imprimir("El avatar " + jug.getAvatar().getID() + " ha pasado por salida, por lo que cobra: " + formato.format(salida.getDineroEspecial()) + "€");
        }

        jug.getAvatar().setVeces_casillas(jug.getPosicion());
        jug.getAvatar().getCasilla().frecuenciaVisita(); // Aumenta en 1 las veces que ha pasado un jugador por una casilla

        return casillas.get(jug.getPosicion());
    }

    // Métodos para el movimiento avanzado
    public void moverseAtras(Jugador jug, int pasos){
        jug.setPosicion(jug.getPosicion() - pasos);
        if (jug.getPosicion() < 0) {
            jug.setPosicion(40 + jug.getPosicion());
            jug.setVuelta(jug.getVuelta()-1);
            jug.setVueltasTotales(jug.getVueltasTotales()-1);
        }
    }

    public abstract void moverEnAvanzado(Jugador jug, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas);
    public abstract void moverseEspecial(Jugador jug, int casillasRecorridas, String sentido, int dados, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, Estadisticas estadisticas);

}


