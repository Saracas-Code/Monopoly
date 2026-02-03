package com.example.Monopoly.ElementosJuego;

import java.util.ArrayList;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import com.example.Monopoly.ElementosJuego.util.Constantes;

public final class Grupo extends Casilla{

    private final ArrayList<Solar> negro;
    private final ArrayList<Solar> cyan;
    private final ArrayList<Solar> rosa;
    private final ArrayList<Solar> amarillo;
    private final ArrayList<Solar> rojo;
    private final ArrayList<Solar> morado;
    private final ArrayList<Solar> verde;
    private final ArrayList<Solar> azul;

    public Grupo(Jugador banca){
        super("Grupo", "inf", banca,"color");
        negro = new ArrayList<>(2);
        cyan = new ArrayList<>(3);
        rosa = new ArrayList<>(3);
        amarillo = new ArrayList<>(3);
        rojo = new ArrayList<>(3);
        morado = new ArrayList<>(3);
        verde = new ArrayList<>(3);
        azul = new ArrayList<>(2);
    }

    //Setters
//    public void setNegro(ArrayList<Solar> negro) {this.negro = negro;}
//    public void setCyan(ArrayList<Solar> cyan) {this.cyan = cyan;}
//    public void setRosa(ArrayList<Solar> rosa) {this.rosa = rosa;}
//    public void setAmarillo(ArrayList<Solar> amarillo) { this.amarillo = amarillo; }
//    public void setRojo(ArrayList<Solar> rojo) {this.rojo = rojo;}
//    public void setMorado(ArrayList<Solar> morado) {this.morado = morado;}
//    public void setVerde(ArrayList<Solar> verde) {this.verde = verde;}
//    public void setAzul(ArrayList<Solar> azul) {this.azul = azul;}

    //Getters
    public ArrayList<Solar> getNegro() {
        return negro;
    }
    public ArrayList<Solar> getCyan() {
        return cyan;
    }
    public ArrayList<Solar> getRosa() {
        return rosa;
    }
    public ArrayList<Solar> getAmarillo() {
        return amarillo;
    }
    public ArrayList<Solar> getRojo() {
        return rojo;
    }
    public ArrayList<Solar> getMorado() {
        return morado;
    }
    public ArrayList<Solar> getVerde() {
        return verde;
    }
    public ArrayList<Solar> getAzul() {
        return azul;
    }

    //OTROS MÉTODOS
    public void anhadirGrupo(Propiedad propiedad){
        if(propiedad instanceof Solar solar) {
            switch (solar.getGrupo()){
                case "Negro" -> negro.add(solar);
                case "Cyan" -> cyan.add(solar);
                case "Rosa" -> rosa.add(solar);
                case "Amarillo" -> amarillo.add(solar);
                case "Rojo" -> rojo.add(solar);
                case "Morado" -> morado.add(solar);
                case "Verde" -> verde.add(solar);
                case "Azul" -> azul.add(solar);
            }
        }
    }

    public ArrayList<Solar> buscarGrupo(Solar solar) {
        return switch (solar.getGrupo()) {
            case "Negro" -> negro;
            case "Cyan" -> cyan;
            case "Rosa" -> rosa;
            case "Amarillo" -> amarillo;
            case "Rojo" -> rojo;
            case "Morado" -> morado;
            case "Verde" -> verde;
            case "Azul" -> azul;
            default -> negro;
        };
    }

    public ArrayList<Solar> buscarGrupo(String colorgrupo) {
        return switch (colorgrupo) {
            case "Negro" -> negro;
            case "Cyan" -> cyan;
            case "Rosa" -> rosa;
            case "Amarillo" -> amarillo;
            case "Rojo" -> rojo;
            case "Morado" -> morado;
            case "Verde" -> verde;
            case "Azul" -> azul;
            default -> negro;
        };
    }


    public void toString(Solar solar){
        Juego.consola.imprimir("""
                    {
                        propiedad: %s
                        casas: [%s]
                        hoteles: [%s]
                        piscinas: [%s]
                        pistasDeDeporte: [%s]
                        alquiler: %s
                        %s
                    }
                        """.formatted(solar.getColor() + solar.getNombre() + Constantes.ANSI_RESET, solar.toString("casa"),
                solar.toString("hotel"), solar.toString("piscina"), solar.toString("pista"),
                formato.format(solar.getAlquilerAct()), solar.quePuedesConstruir()));
    }

    //Abstract de la clase Casilla
    @Override
    public void tratarCasilla(Jugador jug, ArrayList<Jugador> jugadores, Tablero tablero, Jugador banca, int resultadoDados){

    }

    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores){
        return "";
    }

}


