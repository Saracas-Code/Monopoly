package com.example.Monopoly.ElementosJuego.propiedades;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoEdificarException;
import com.example.Monopoly.DinamicaJuego.exceptions.NoHipotecaException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.edificios.Edificio;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import java.util.ArrayList;
import java.util.Iterator;

public final class Solar extends Propiedad {

    private String grupo;
    private final int[] numEdificios; // [numCasas, numHoteles, numPiscinas, numPistas]
    private ArrayList<Edificio> edificiosConstruidos;


    public Solar(String nombre, String color, double precioInicial, String grupo, String inf, Jugador banca) {
        super(nombre, inf, banca, precioInicial, color, precioInicial*0.1);
        this.grupo = grupo;
        numEdificios = new int[4];
        edificiosConstruidos = new ArrayList<>();
    }


    public String getGrupo(){ return grupo; }
    public int[] getNumEdificios() { return numEdificios; }
    public ArrayList<Edificio> getEdificiosConstruidos() { return edificiosConstruidos; }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }
    public void setNumEdificios(int tipoEdificio, int numEdificios) {
        this.numEdificios[tipoEdificio] = numEdificios;
    }
    public void setEdificiosConstruidos(ArrayList<Edificio> edificiosConstruidos) {
        this.edificiosConstruidos = edificiosConstruidos;
    }


    @Override
    public String informacionEspecifica(Tablero tablero, ArrayList<Jugador> listaJugadores) {
        return """
                {
                    tipo: Solar
                    grupo: %s
                    propietario: %s
                    valor: %s
                    alquiler: %s
                    valor hotel: %s
                    valor casa: %s
                    valor piscina: %s
                    valor pista de deporte: %s
                    alquiler una casa: %s
                    alquiler dos casas: %s
                    alquiler tres casas: %s
                    alquiler cuatro casas: %s
                    alquiler hotel: %s
                    alquiler piscina: %s
                    alquiler pista de deporte: %s
                }""".formatted(grupo, getPropietario().getNombre(), formato.format(getPrecioAct()), formato.format(getAlquilerAct()), formato.format(getPrecioAct() * 0.6), formato.format(getPrecioAct() * 0.6), formato.format(getPrecioAct() * 0.4), formato.format(getPrecioAct() * 1.25),
                formato.format(getAlquilerAct() * 5), formato.format(getAlquilerAct() * 15), formato.format(getAlquilerAct() * 35), formato.format(getAlquilerAct() * 50), formato.format(getAlquilerAct() * 70), formato.format(getAlquilerAct() * 25), formato.format(getAlquilerAct() * 25));
    }

    // toString para edificios
    public String toString(String tipo) {
        String resultado = "";
        for (Edificio edificio : edificiosConstruidos) {
            String nombre = edificio.nombreEdificio(edificio.getID());
            if (nombre.equals(tipo)) {
                resultado += " " + edificio.getID() + " ";
            }
        }
        return resultado;
    }

    public boolean propietarioGrupo(Jugador jug, Tablero tablero) {
        int propiedades = 0;

        Jugador propietario = getPropietario();
        ArrayList<Solar> grupoSolar = tablero.getGrupo().buscarGrupo(this);

        if(propietario.getNombre().equals("BANCA")) return false;

        for (Solar solar : grupoSolar) {
            if (solar.getPropietario() == propietario) {
                propiedades++;
            }
        }
        return grupoSolar.size() == propiedades;
    }

    // Devuelve el alquiler que debe pagar el jugador (dependiendo de si es propietario del grupo o no y de los edificios)
    @Override
    public double alquiler(Jugador propietario, Tablero tablero) {

        // Inicializar el alquiler actual
        setAlquilerAct(getAlquilerInicial());

        // Comprueba si el propietario de la casilla es propietario de todo el grupo
        if (propietarioGrupo(propietario, tablero)) {
            Juego.consola.imprimir("El jugador " + propietario.getNombre() + " es propietario de todo el grupo");
            setAlquilerAct(getAlquilerAct()*2);
        }

        // Añade al alquiler actual el valor de los edificios construidos
        for (Edificio edificio : edificiosConstruidos) {
            Juego.consola.imprimir("También debe pagar el alquiler del edificio " + edificio.getID());
            setAlquilerAct(getAlquilerAct() + edificio.getMultiplicadorAlquiler() * getAlquilerInicial());
        }

        // Si no tiene todo el grupo, paga el alquiler normal
        return getAlquilerAct();
    }


    //// FUNCIONES PARA GESTIONAR LOS EDIFICIOS

    // Comprueba si una casilla tiene edificios
    public boolean tieneEdificios() {
        for (int i = 0; i < numEdificios.length; i++) {
            if (numEdificios[i] != 0)
                return true;
        }
        return false;
    }

    // Añade un edificio al arraylist de edificios de la casilla
    public void añadirEdificio(Edificio edificioConstruido) {
        edificiosConstruidos.add(edificioConstruido);
    }

    public void eliminarEdificio(Edificio edificioEliminar) {
        int i = 0;
        for (Edificio edificio : edificiosConstruidos) {
            if (edificio == edificioEliminar) {
                edificiosConstruidos.remove(i);
                break;
            }
            i++;
        }
    }

    // Condiciones de hipotecas para solares
    @Override
    public void puedeHipotecar(Jugador jug) throws NoHipotecaException {

        // Si tiene edificios construidos en esa casilla
        if (!edificiosConstruidos.isEmpty()) {
            throw new NoHipotecaException("La casilla " + getNombre() + " tiene edificios construidos, no se puede hipotecar");
        }

        super.puedeHipotecar(jug);
    }

    ////// FUNCIONES EDIFICAR

    // Acción de edificar en la casilla del jugador
    public int edificar(Jugador jug, Edificio edificio, Tablero tablero, int numEdificio, ArrayList<Edificio> construccionesEdificadas) {

        try {
            edificio.posibleEdificar(jug, tablero);
        } catch (NoEdificarException noEdificarException) {
            Juego.consola.imprimir(noEdificarException.getMessage());
            return numEdificio;
        }

        //Para saber después qué posición tiene en el contador de cantidad de edificios
        int i = edificio.numEdificioNombre(edificio.nombreEdificio(edificio.getID()));
        double coste = edificio.getCoste();

        Solar solar = (Solar) jug.getAvatar().getCasilla();

        Juego.consola.imprimir("El jugador " + jug.getNombre() + " ha conseguido edificar " + edificio.getID() + " en la casilla " + jug.getAvatar().getCasilla().getNombre());
        solar.setNumEdificios(i, solar.getNumEdificios()[i] + 1);
        solar.añadirEdificio(edificio);
        jug.setEdificios(edificio);
        jug.setFortuna(jug.getFortuna() - coste);
        jug.getEstadisticas().setDineroInvertido(jug.getEstadisticas().getDineroInvertido() + coste);
        solar.setFortunaInvertida(solar.getFortunaInvertida() + coste);
        jug.printFortuna();
        numEdificio++;
        construccionesEdificadas.add(edificio);
        edificio.actualizarAlquilerConEdificios(jug);

        // Si estamos edificando un hotel, eliminamos las 4 casas de esa casilla
        if (edificio.nombreEdificio(edificio.getID()).equals("hotel")) {

            Solar casillaEdificar = (Solar) jug.getAvatar().getCasilla();

            eliminarCasas(solar.getEdificiosConstruidos(), casillaEdificar);
            eliminarCasas(jug.getEdificios(), casillaEdificar);

            // Seteamos el número de casas que hay en la casilla a 0
            solar.setNumEdificios(0,0);
        }

        return numEdificio;
    }

    private static void eliminarCasas(ArrayList<Edificio> edificios, Solar casillaEdificar) {
        Iterator<Edificio> iterador = edificios.iterator();

        while (iterador.hasNext()) {
            Edificio elemento = iterador.next();

            // Condición para la eliminación (eliminar elementos que contengan la letra especificada)
            if (elemento.getID().startsWith("casa" + "-")) {
                iterador.remove();
                casillaEdificar.eliminarEdificio(elemento); // Quita las casas contruidas en esta casilla
            }
        }
    }

    // Edificios posibles para construir
    public String quePuedesConstruir() {

        int numCasas = numEdificios[0];
        int numHoteles = numEdificios[1];
        int numPiscinas = numEdificios[2];
        int numPistas = numEdificios[3];
        boolean sonDos = false;
        String posibilidad = "-";

        if (grupo.equals("Negro") || grupo.equals("Añil"))
            sonDos = true;

        // ¿Cuántas casas puedes construir?
        switch (numHoteles) {
            case 0, 1 -> // 0 o 1 hotel
                posibilidad += "Puedes construir " + (4 - numCasas) + " casas\n";
            case 2 -> {
                // 2 hoteles para grupos negro y añil
                if (sonDos)
                    posibilidad += "Puedes construir " + (2 - numCasas) + " casas\n";
                // 2 hoteles para el resto de grupos
                else
                    posibilidad += "Puedes construir " + (4 - numCasas) + " casas\n";
            }
            case 3 -> {
                if (sonDos)
                    posibilidad += "ERROR: tienes 3 hoteles en un grupo: negro o añil\n";
                // 3 hoteles para el resto del grupo
                else
                    posibilidad += "Puedes construir " + (3 - numCasas) + " casas\n";
            }
            default -> posibilidad += "ERROR: tienes más de 3 hoteles";
        }

        // ¿Cuantos hoteles puedes construir?
        if (numCasas == 4) {
            switch (numHoteles) {
                case 0, 1 -> {
                    // 0 o 1 hotel
                    if (sonDos)
                        posibilidad += "\t-Puedes construir " + (2 - numHoteles) + " hoteles\n";
                    else
                        posibilidad += "\t-Puedes construir " + (3 - numHoteles) + " hoteles\n";
                }
                case 2 -> {
                    // 2 hoteles para grupos negro y añil
                    if (sonDos)
                        posibilidad += "\t-No puedes construir más hoteles en este grupo\n";
                    // 2 hoteles para el resto de grupos
                    else
                        posibilidad += "\t-Puedes construir " + (3 - numHoteles) + " hoteles\n";
                }
                case 3 -> {
                    if (sonDos)
                        posibilidad += "\tERROR: tienes 3 hoteles en un grupo: negro o añil\n";
                    // 3 hoteles para el resto del grupo
                    else
                        posibilidad += "\t-No puedes construir más hoteles en ese grupo\n";
                }
                default -> posibilidad += "\tERROR: tienes más de 3 hoteles\n";
            }
        } else
            posibilidad += "\t-No puedes construir hoteles porque necesitas tener 4 casas\n";

        // ¿Cuantas piscinas puedes construir?
        if (numHoteles >= 1 && numCasas >= 2) {
            switch (numPiscinas) {
                case 0, 1 -> {
                    if (sonDos)
                        posibilidad += "\t-Puedes construir " + (2 - numPiscinas) + " piscinas\n";
                    else
                        posibilidad += "\t-Puedes construir " + (3 - numPiscinas) + " piscinas\n";
                }
                case 2 -> {
                    if (sonDos)
                        posibilidad += "\t-No puedes construir más piscinas\n";
                    else
                        posibilidad += "\t-Puedes construir " + (3 - numPiscinas) + " piscinas\n";
                }
                case 3 -> {
                    if (sonDos)
                        posibilidad += "\tERROR: tienes 3 piscinas un grupo negro o añil\n";
                    else
                        posibilidad += "\t-No puedes construir más piscinas en ese grupo\n";
                }
                default -> posibilidad += "\tERROR: tienes más de 3 piscinas\n";
            }
        } else
            posibilidad += "\t-No puedes construir piscinas porque necesitas tener al menos 1 hotel y 2 casas\n";

        // ¿Cuantas pistas de deporte puedes construir?
        if (numHoteles >= 2) {
            switch (numPistas) {
                case 0, 1 -> {
                    if (sonDos)
                        posibilidad += "\t-Puedes construir " + (2 - numPiscinas) + " pistas";
                    else
                        posibilidad += "\t-Puedes construir " + (3 - numPiscinas) + " pistas";
                }
                case 2 -> {
                    if (sonDos)
                        posibilidad += "\t-No puedes construir más piscinas";
                    else
                        posibilidad += "\t-Puedes construir " + (3 - numPiscinas) + " pistas";
                }
                case 3 -> {
                    if (sonDos)
                        posibilidad += "\tERROR: tienes 3 pistas un grupo negro o añil";
                    else
                        posibilidad += "\t-No puedes construir más pistas en ese grupo";
                }
                default -> posibilidad += "\tERROR: tienes más de 3 pistas";
            }
        } else
            posibilidad += "\t-No puedes construir pistas de deporte porque necesitas tener al menos 2 hoteles\n";

        return posibilidad;
    }



}




