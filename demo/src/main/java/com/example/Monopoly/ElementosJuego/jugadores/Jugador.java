package com.example.Monopoly.ElementosJuego.jugadores;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.edificios.Edificio;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import com.example.Monopoly.ElementosJuego.util.Constantes;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Objects;

public final class Jugador {

    private int ascii;
    private int turnosCarcel;
    private int vuelta, vueltasTotales;
    private boolean encarcelado, dobles;
    private double fortuna, fortunaTotal;
    private int contadorLanzamientos, contadorLanzamientosTotales, posicion;
    private Avatar avatar;
    private String nombre;
    private boolean bancarrota;
    private Estadisticas estadisticas;
    private ArrayList<Propiedad> propiedades;
    private final ArrayList<Propiedad> hipotecas;
    private final ArrayList<Edificio> edificios;
    private double deuda;
    private final ArrayList<Trato> tratosRecibidos;
    private ArrayList<Trato> tratosPropuestos;
    private ArrayList<Integer> turnosSinAlquiler;
    private ArrayList<Propiedad> propiedadesNoPagasAlquiler;

    // Constructores -> TENEMOS 2 CONSTRUCTORES
    // Jugador estándar
    public Jugador(String nombreJugador, String avatarJugador, char asciiJugador, double salario, Tablero tablero){

        dobles = true;                      //se inicializa en true para poder tirar la primera vez
        ascii = asciiJugador;
        posicion = 0;
        turnosCarcel = 0;
        vuelta = 0;
        encarcelado = false;
        nombre = nombreJugador;
        contadorLanzamientos = 0;
        contadorLanzamientosTotales = 0;
        bancarrota = false;
        turnosSinAlquiler = new ArrayList<>();
        propiedadesNoPagasAlquiler = new ArrayList<>();

        // Creación de los avatares en función de su tipo
        switch (avatarJugador){
            case "Pelota" -> avatar = new Pelota(ascii, nombre, tablero);
            case "Coche" -> avatar = new Coche(ascii, nombre, tablero);
            case "Esfinge" -> avatar = new Esfinge(ascii, nombre, tablero);
            case "Sombrero" -> avatar = new Sombrero(ascii, nombre, tablero);
        }

        fortuna = (200000 * (23.8576907)) / 3;
        propiedades = new ArrayList<>();
        hipotecas = new ArrayList<>();
        edificios = new ArrayList<>();
        estadisticas = new Estadisticas();
        deuda = 0;
        tratosRecibidos = new ArrayList<>();
        tratosPropuestos = new ArrayList<>();
    }

    // JUGADOR ESPECIAL. La Banca tiene todas las propiedades iniciales del juego, además de dinero infinito
    public Jugador(){
        nombre = "BANCA";
        ascii = 0;
        avatar = null;
        turnosCarcel = 0;
        vuelta = 0;
        contadorLanzamientos = 0;
        contadorLanzamientosTotales = 0;
        encarcelado = false;
        fortuna = 0;             //Inicializamos a 0 pero hace referencia a infinito (siempre va a tener dinero)
        propiedades = new ArrayList<>();
        hipotecas = new ArrayList<>();
        edificios = new ArrayList<>();
        bancarrota = false;
        estadisticas = new Estadisticas();
        deuda = 0;
        tratosRecibidos = new ArrayList<>();
        turnosSinAlquiler = null;
        propiedadesNoPagasAlquiler = null;
    }

    //Setters
    public void setFortuna(double dinero){
        fortuna = dinero;
    }
    public void setDobles(boolean dobles) { this.dobles = dobles; }
    public void setPropiedades(ArrayList<Propiedad> propiedades){
        this.propiedades = propiedades;
    }
    public void setTurnosCarcel(int turnosCarcel){ this.turnosCarcel = turnosCarcel;}
    public void setEncarcelado(boolean situacion){ encarcelado = situacion; }
    public void setPosicion(int posicion) { this.posicion = posicion; }
    public void setContadorLanzamientos(int numLanzamientos) { contadorLanzamientos = numLanzamientos; }
    public void setVuelta(int vuelta){
        this.vuelta = vuelta;
    }
    public void setBancarrota(boolean opcion) { bancarrota = opcion; }
    public void setEstadisticas(Estadisticas estadisticas) { this.estadisticas = estadisticas;}
    public void setEdificios(Edificio edificio){ edificios.add(edificio); }
    public void setContadorLanzamientosTotales(int contadorLanzamientosTotales) { this.contadorLanzamientosTotales = contadorLanzamientosTotales; }
    public void setVueltasTotales(int vueltasTotales) {
        this.vueltasTotales = vueltasTotales;
    }
//    public void setHipotecas(Propiedad hipotecada){ hipotecas.add(hipotecada); }
//    public void setFortunaTotal(double fortunaTotal) {this.fortunaTotal = fortunaTotal;}
    public void setDeuda(double deuda) { this.deuda = deuda; }

    public void setTurnosSinAlquiler(ArrayList<Integer> turnosSinAlquiler) {
        this.turnosSinAlquiler = turnosSinAlquiler;
    }

    public void setPropiedadesNoPagasAlquiler(ArrayList<Propiedad> propiedadesNoPagasAlquiler) {
        this.propiedadesNoPagasAlquiler = propiedadesNoPagasAlquiler;
    }

    //public void setTratosRecibidos(ArrayList<Trato> tratos) { tratosRecibidos = tratos; }
    //public void setAscii(int ascii) { this.ascii = ascii; }                   //Nunca va a cambiar el valor del ascii
    //public void setNombre(String nombre) { this.nombre = nombre; }            //Nunca va a cambiar el nombre del jugador
    //public void setAvatar(Avatar avatar) { this.avatar = avatar; }            //Nunca va a cambiar el avatar asignado

    //Getters
    public int getAscii(){
        return ascii;
    }
    public boolean getDobles() { return dobles; }
    public Avatar getAvatar(){
        return avatar;
    }
    public String getNombre(){
        return nombre;
    }
    public double getFortuna(){
        return fortuna;
    }
    public int getTurnosCarcel(){ return turnosCarcel;}
    public boolean getEncarcelado(){ return encarcelado;}
    public int getPosicion(){ return posicion; }
    public ArrayList<Propiedad> getPropiedades(){
        return propiedades;
    }
    public int getContadorLanzamientos() { return contadorLanzamientos; }
    public int getVuelta(){ return vuelta; }
    public boolean getBancarrota() { return bancarrota; }
    public Estadisticas getEstadisticas() { return estadisticas; }
    public ArrayList<Edificio> getEdificios(){ return edificios; }
    public int getContadorLanzamientosTotales(){ return contadorLanzamientosTotales; }
    public int getVueltasTotales() {
        return vueltasTotales;
    }
    public ArrayList<Propiedad> getHipotecas(){ return hipotecas; }
    public double getFortunaTotal() {
        return fortunaTotal;
    }
    public double getDeuda() { return deuda; }
    public ArrayList<Trato> getTratosRecibidos() {
        return tratosRecibidos;
    }
    public ArrayList<Trato> getTratosPropuestos() {return tratosPropuestos;}

    public ArrayList<Integer> getTurnosSinAlquiler() {
        return turnosSinAlquiler;
    }

    public ArrayList<Propiedad> getPropiedadesNoPagasAlquiler() {
        return propiedadesNoPagasAlquiler;
    }
    //OTROS MÉTODOS

    // Formato para escribir doubles con 2 decimales
    DecimalFormat formato = new DecimalFormat("0.00");

    public void añadirPropiedad (Propiedad propiedad) { propiedades.add(propiedad); }

    public void añadirHipotecas (Propiedad hipotecada) { hipotecas.add(hipotecada); }

    public void quitarHipotecas (Propiedad hipotecada) { hipotecas.remove(hipotecada); }

    public boolean esEnCasilla (String nombre)
    {
        return getAvatar().getCasilla().getNombre().equals(nombre);
    }
    public Jugador obtenerJugador (String jugador, ArrayList<Jugador> listaJugadores) {
        for(Jugador jug : listaJugadores){
            if(jug.getNombre().equals(jugador)){
                return jug;
            }
        }
        return null;
    }

    public void quitarPropiedad(Propiedad propiedad) { propiedades.remove(propiedad); }

    @Override          //PARA DIFERENCIAR DEL ...@...
    public String toString() {
        return
              """
              {
                Nombre: %s
                Avatar: %c
                Fortuna: %s
                Propiedades: [%s]
                Hipotecas: [%s]
                Edificios: [%s]
              }""".formatted(nombre, (char) ascii, formato.format(fortuna), toStringCasillas(propiedades), toStringHipotecas(hipotecas), toStringEdificios(edificios));
    }

    public String toStringCasillas(ArrayList<Propiedad> propiedades){
        
        String resultado = " ";

        for (Propiedad propiedad : propiedades) {
            Objects.requireNonNull(propiedad,
            "BUG: casillaADeshipotecar no puede ser null en puedeDeshipotecar");

            if(propiedad instanceof Solar)
                resultado += propiedad.getColor() + propiedad.getNombre() + Constantes.ANSI_RESET;
            else resultado += propiedad.getNombre();
            resultado += " ";
        }
        return resultado;
    }

    public String toStringHipotecas(ArrayList<Propiedad> hipotecas){
        String resultado = " ";
        for (Propiedad propiedad : hipotecas) {
            resultado += propiedad.getColor() + propiedad.getNombre() + Constantes.ANSI_RESET;
            resultado += " ";
        }
        return resultado;
    }

    public String toStringEdificios(ArrayList<Edificio> construcciones){
        String resultado = " ";
        for (Edificio edificio : construcciones) {
            resultado += edificio.getID();
            resultado += " ";
        }
        return resultado;
    }

    public String toStringEstadisticas() {
        return  """
                {
                  Dinero invertido: %s
                  Pago de tasas e impuestos: %s
                  Pago de alquileres: %s
                  Cobro de alquileres: %s
                  Cobro de la casilla de salida: %s
                  Cobro de inversiones, premios o del bote: %s
                  Veces en la cárcel: %d                              
                }""".formatted(formato.format(estadisticas.getDineroInvertido()), formato.format(estadisticas.getPagoTasasEImpuestos()), formato.format(estadisticas.getPagoDeAlquileres()), formato.format(estadisticas.getCobroDeAlquileres()), formato.format(estadisticas.getPasarPorCasillaDeSalida()), formato.format(estadisticas.getPremiosInversionesOBote()), estadisticas.getVecesEnLaCarcel());
    }

    public void describirJugador() {
        Juego.consola.imprimir(
                """
                {
                    Nombre: %s
                    Avatar: %c
                }
                """.formatted(nombre, (char) ascii));
    }

    public void printFortuna () {
        Juego.consola.imprimir("Tu fortuna actual es " + formato.format(fortuna));
    }

    public void calcularFortunaTotal() {

        double fortunaCasillas = 0, fortunaConstrucciones = 0;

        if(propiedades != null) {
            for (Propiedad propiedad : propiedades)
                fortunaCasillas += propiedad.getPrecioAct();
        }

        if(!edificios.isEmpty()) {
            for (Edificio edificio : edificios)
                fortunaConstrucciones += edificio.getCoste();
        }
        fortunaTotal = fortuna + fortunaCasillas + fortunaConstrucciones;
    }

    // FUNCIONES TRATO
    public void añadirTratoPropuesto (Trato trato) { tratosPropuestos.add(trato);}
    public void eliminarTratoPropuesto (Trato trato) { tratosPropuestos.remove(trato);}
    public Trato propusisteTrato (String tratoEncontrar) {

        for (Trato trato : tratosPropuestos) {
            if (trato.getID().equals(tratoEncontrar))
                return trato;
        }

        return null;
    }
    public void añadirTrato(Trato trato) { tratosRecibidos.add(trato); }
    public void eliminarTratoRecibido(Trato trato) { tratosRecibidos.remove(trato); }
    public Trato tienesTrato (String tratoEncontrar) {

        for (Trato trato : tratosRecibidos) {
            if (trato.getID().equals(tratoEncontrar))
                return trato;
        }

        return null;
    }
    public void aceptarTrato (String trato) {

        Trato tratoRecibido = tienesTrato(trato);

        if (tratoRecibido == null) {
            Juego.consola.imprimir("El trato que intentas aceptar no existe");
            return;
        }

        tratoRecibido.aceptarTrato();
    }
}


