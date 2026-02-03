package com.example.Monopoly.ElementosJuego.propiedades;

import com.example.Monopoly.DinamicaJuego.app.Estadisticas;
import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoCompraException;
import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.DinamicaJuego.exceptions.NoHipotecaException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;
import java.util.Objects;

public abstract class Propiedad extends Casilla{

    private final double precioInicial;
    private double precioAct;
    private double alquilerInicial;
    private double alquilerAct;
    private double fortunaInvertida;
    private double fortunaGanada;
    private boolean estaHipotecada;

    public Propiedad(String nombre, String inf, Jugador banca, double precioInicial, String color, double alquilerInicial) {
        super(nombre, inf, banca, color);
        this.precioInicial = precioInicial;
        this.alquilerInicial = alquilerInicial;
        precioAct = precioInicial;
        alquilerAct = alquilerInicial;
        fortunaInvertida = 0;

    }

    //Getters
    public double getPrecioAct() { return precioAct; }
    public double getPrecioInicial() { return precioInicial; }
    public double getAlquilerAct() { return alquilerAct; }
    public double getFortunaInvertida() {
        return fortunaInvertida;
    }
    public double getFortunaGanada() {
        return fortunaGanada;
    }
    public boolean getEstaHipotecada() {
        return estaHipotecada;
    }
    public double getAlquilerInicial() { return alquilerInicial; }

    //Setters
    public void setAlquilerAct (double alquiler) {
        alquilerAct = alquiler;
    }
    public void setPrecioAct (double precio) { precioAct = precio; }
    public void setAlquilerInicial(double alquilerInicial) {
        this.alquilerInicial = alquilerInicial;
    }
    public void setEstaHipotecada (boolean esta) { estaHipotecada = esta; }
    public void setFortunaInvertida (double fortuna) { fortunaInvertida = fortuna; }
    public void setFortunaGanada (double fortuna) { fortunaGanada = fortuna; }

    //    public void setAlquilerInicial (double alquiler) { alquilerInicial = alquiler; }
//    public void setPrecioInicial (double precio) {precioInicial = precio;}
    public boolean perteneceAJugador(Jugador jug){
        return this.getPropietario() == jug;
    }
    
    @Override
    public abstract String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores);

    // Hace las comprobaciones para ver si tiene que pagar el alquiler
    public boolean tieneQuePagar (Jugador jug) {

        // Comprueba si no le pertenece a la banca ni a ti
        if (getPropietario().getNombre().equals("BANCA") || getPropietario().getNombre().equals(jug.getNombre()))
            return false;

        else if (getEstaHipotecada()) {
            System.out.println("TE SALVASTE. Esa casilla de servicio está hipotecada así que no pagas el alquiler");
            return false;
        }

        return true;
    }

    // Tratar una propiedad = pagar alquiler
    @Override
    public void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados) {
        if (tieneQuePagar(jug))
            jugPagaAlquiler(jug, tablero);
    }

    private void puedeComprarCasilla(Jugador jug, Casilla casillaAct) throws NoCompraException {

       if (!casillaAct.estaAvatar(jug)) {
           throw new NoCompraException("¡AY! No puedes comprar una casilla en la que no estás");
        }

        else if (!casillaAct.getPropietario().getNombre().equals("BANCA") && !perteneceAJugador(jug)) {
            throw new NoCompraException("No se pude comprar una casilla que ya tiene propietario");
        }

        else if ((jug.getFortuna() - precioAct) < 0) {
           throw new NoCompraException("El jugador " + jug.getNombre() + " no tiene dinero suficiente para comprar esa propiedad");
        }

    }

    public void comprar(Jugador jug, Tablero tablero, Estadisticas estadisticas, Propiedad propiedad) {

        alquilerAct = alquiler(jug, tablero);

        try {
            puedeComprarCasilla(jug, propiedad);
        } catch (NoCompraException noCompraException) {
            Juego.consola.imprimir(noCompraException.getMessage());
            return;
        }

        jug.setFortuna(jug.getFortuna() - precioAct);
        fortunaInvertida = fortunaInvertida + precioAct;
        estadisticas.setDineroInvertido(estadisticas.getDineroInvertido() + precioAct);
        Juego.consola.imprimir("El jugador " + jug.getNombre() + " compra la casilla " + propiedad.getNombre() + " por " + formato.format(precioAct));
        jug.printFortuna();
        jug.añadirPropiedad(propiedad);
        tablero.getCasilla(propiedad.getNombre()).setPropietario(jug);
    }

    //// FUNCIONES PARA HIPOTECAR

    public void puedeHipotecar (Jugador jug) throws NoHipotecaException {

        // Si no es el propietario
        if (!getPropietario().getNombre().equals(jug.getNombre())) {
            throw new NoHipotecaException("La casilla " + getNombre() + " no es de tu propiedad");
        }
        // Si ya está hipotecada
        else if (estaHipotecada) {
            throw new NoHipotecaException("La casilla " + getNombre() + " ya está hipotecada");
        }
    }

    public void hipotecar(Jugador jug, Propiedad casilla, Jugador banca) {

        try{
            puedeHipotecar(jug);
        } catch (NoHipotecaException noHipotecaException) {
            Juego.consola.imprimir(noHipotecaException.getMessage());
            return;
        }

        casilla.setPropietario(banca);
        jug.quitarPropiedad(casilla);
        jug.setFortuna(jug.getFortuna() + precioInicial/2);

        if(jug.getDeuda() -  jug.getFortuna() < 0) {
            jug.setFortuna(jug.getDeuda() -  jug.getFortuna());
            jug.getAvatar().getCasilla().getPropietario().setFortuna(jug.getDeuda() -  jug.getFortuna());
            jug.setDeuda(0);
            jug.setBancarrota(false);
        }
        else{
            jug.getAvatar().getCasilla().getPropietario().setFortuna(jug.getDeuda() -  jug.getFortuna());
            jug.setDeuda(jug.getDeuda() -  jug.getFortuna());
            jug.setFortuna(0);
        }
        estaHipotecada = true;
        jug.añadirHipotecas(casilla);

        Juego.consola.imprimir("La casilla " + getNombre() + " pasa a estar hipotecada, no se cobrará su alquiler");
    }

    private void puedeDeshipotecar (Jugador jug, double coste, Casilla casillaADeshipotecar) throws NoHipotecaException{
        
        Objects.requireNonNull(casillaADeshipotecar,
            "BUG: casillaADeshipotecar no puede ser null en puedeDeshipotecar");
            
        // Si no es una propiedad hipotecada del jugador
        boolean esMiCasilla = false;

        for (Casilla casilla : jug.getHipotecas()) {
            if (casillaADeshipotecar == casilla)
                esMiCasilla = true;
        }
        if (!esMiCasilla){
            throw new NoHipotecaException("La casilla " + casillaADeshipotecar.getNombre() + " no ha sido hipotecada por " + jug.getNombre() + ", asi que no puede deshipotecarla");
        }
        // Si no es una casilla comprable
        if (casillaADeshipotecar instanceof Propiedad){
            throw new NoHipotecaException("La casilla introducida no es un solar ni un transporte ni un servicio");
        }
        // Si no está hipotecada
        else if (!estaHipotecada) {
            throw new NoHipotecaException("La casilla " + casillaADeshipotecar.getNombre() + " no está hipotecada");
        }
        // Si no puede pagarlo
        else if (jug.getFortuna() < coste) {
            throw new NoHipotecaException("El jugador " + jug.getNombre() + " no tiene dinero suficiente para deshipotecar " + casillaADeshipotecar.getNombre());
        }
    }

    public void deshipotecar (Jugador jug, Propiedad casilla) {

        double coste = precioInicial*1.10/2;

        try{
            puedeDeshipotecar(jug, coste, casilla);
        } catch (NoHipotecaException noHipotecaException) {
            Juego.consola.imprimir(noHipotecaException.getMessage());
            return;
        }

        //Acciones de deshipotecar
        casilla.setPropietario(jug);
        jug.añadirPropiedad(casilla);
        jug.setFortuna(jug.getFortuna() - coste);
        estaHipotecada = false;
        jug.quitarHipotecas(casilla);

        Juego.consola.imprimir(jug.getNombre() + " paga " + formato.format(coste) + " por deshipotecar la casilla " + casilla.getNombre() + " ha sido deshipotecada, se volverá a cobrar su alquiler");
    }

    // Función para calcular el alquiler de la casilla
    public abstract double alquiler(Jugador propietario, Tablero tablero);

    // El jugador paga el alquiler correspondiente a la Csilla destino
    public void jugPagaAlquiler(Jugador jug, Tablero tablero) {

        setAlquilerAct(alquiler(getPropietario(), tablero));

        if (jug.getPropiedadesNoPagasAlquiler().contains(this)){
            Juego.consola.imprimir("No pagas alquiler por el trato que has hecho");
            return;
        }

        if ((jug.getFortuna() - alquilerAct) < 0)
            try {
                jugNoPaga(jug, alquilerAct);
            } catch (NoDineroException noDineroException){
                Juego.consola.imprimir(noDineroException.getMessage());
            }
        else {
            Juego.consola.imprimir("El jugador " + jug.getNombre() + " ha pagado " + formato.format(alquilerAct) + "€ de alquiler");
            jug.setFortuna(jug.getFortuna() - alquilerAct);
            getPropietario().setFortuna(getPropietario().getFortuna() + alquilerAct);
            jug.getEstadisticas().setPagoDeAlquileres(jug.getEstadisticas().getPagoDeAlquileres() + alquilerAct);
            getPropietario().getEstadisticas().setCobroDeAlquileres(getPropietario().getEstadisticas().getCobroDeAlquileres() + alquilerAct);
            setFortunaGanada(fortunaGanada + alquilerAct);
        }

    }


}


