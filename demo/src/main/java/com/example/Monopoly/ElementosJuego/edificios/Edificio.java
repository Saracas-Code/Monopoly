package com.example.Monopoly.ElementosJuego.edificios;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoEdificarException;
import com.example.Monopoly.DinamicaJuego.exceptions.NoVentaException;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class Edificio {

    private final String ID;
    private final Jugador propietario;
    private final Solar solar;
    private final String grupo;
    private final double coste;
    private final int multiplicadoralquiler;

    //CONSTRUCTORES
    public Edificio(String tipo, int numero, Jugador jug, double precio, int multiplicadoralquiler) {

        ID = tipo + "-" + numero;
        propietario = jug;
        solar = (Solar) jug.getAvatar().getCasilla();
        grupo = solar.getGrupo();
        coste = precio;
        this.multiplicadoralquiler = multiplicadoralquiler;
    }

    //Getters
    public String getID() {
        return ID;
    }
    public Jugador getPropietario() {
        return propietario;
    }
    public Solar getSolar() { return solar; }
    public String getGrupo() {
        return grupo;
    }
    public double getCoste() {
        return coste;
    }
    public int getMultiplicadorAlquiler() {
        return multiplicadoralquiler;
    }

    //Setters
    //public void setID();
    //public void setPropietario();
    //public void setSolar();
    //public void setGrupo();
    //public void setCoste();
    //public void setAlquiler();

    DecimalFormat formato = new DecimalFormat("0.00");

    public String nombreEdificio(int i) {
        return switch (i) {
            case 0 -> "Casa";
            case 1 -> "Hotel";
            case 2 -> "Piscina";
            case 3 -> "Pista";
            default -> "ERROR";
        };
    }

    // Separo el nombre del edificio del ID
    public String nombreEdificio(String ID) {
        String[] partes = ID.split("-");
        return partes[0];
    }

    public int numEdificioNombre(String nomEdificio) {
        if (nomEdificio.equals("casa") || nomEdificio.equals("hotel") || nomEdificio.equals("piscina") || nomEdificio.equals("pista")) {
            return switch (nomEdificio) {
                case "casa" -> 0;
                case "hotel" -> 1;
                case "piscina" -> 2;
                case "pista" -> 3;
                default -> -1;
            };
        } else {
            Juego.consola.imprimir("¡AY! Nombre de edificio mal introducido (casa/hotel/piscina/pista");
            return -1;
        }
    }

    public boolean sonDos (Jugador jug) {
        boolean resultado = false;

        Solar solar = (Solar) jug.getAvatar().getCasilla();

        if (solar.getGrupo().equals("Negro") || solar.getGrupo().equals("Añil"))
            resultado = true;

        return resultado;
    }

    // Condiciones para edificar

    public abstract void condicionesEdificarExtra(Jugador jug, String tipoEdificio, int[] numEdificios) throws NoEdificarException;
    public void posibleEdificar(Jugador jug, Tablero tablero) throws NoEdificarException {

        // Comprobaciones sobre el jugador y casillas

        // Si la casilla seleccionada no es un solar
        if (!(jug.getAvatar().getCasilla() instanceof Solar)) {
            throw new NoEdificarException("¡AY! Esa casilla no es un solar\n");
        }

        Solar solar = (Solar) jug.getAvatar().getCasilla();

        // Comprobar si el jugador no tiene el grupo completo y ha pasado menos de 2 veces por la casilla en la que está
        if (!solar.propietarioGrupo(jug, tablero) && jug.getAvatar().getVeces_casillas()[jug.getPosicion()] < 2) {
            throw new NoEdificarException("¡AY! No puedes edificar porque no eres propietario del grupo entero todavía ni has caído 2 veces en la casilla");
        }

        // Comprobar si el jugador es propietario de la casilla, si no: false
        if (!jug.getAvatar().getCasilla().getPropietario().getNombre().equals(jug.getNombre())) {
            throw new NoEdificarException("¡AY! No puedes edificar en una casilla que no es tuya");
        }

        // Comprobar que el jugador tenga dinero suficiente, si no: false
        if ((jug.getAvatar().getCasilla().getPropietario().getFortuna() - coste) < 0) {
            throw new NoEdificarException("El jugador " + jug.getNombre() + " no tiene dinero suficiente para edificar ese edificio");
        }

        boolean sonDos = sonDos(jug);

        int[] numEdificios = solar.getNumEdificios();
        int numCasas = numEdificios[0];
        int numHoteles = numEdificios[1];
        int numPiscinas = numEdificios[2];
        int numPistas = numEdificios[3];

        // Comprobar que no se ha llegado al máximo de edificaciones (dependiendo del grupo en el que estás)
        if (sonDos && (numCasas == 2 && numHoteles == 2 && numPiscinas == 2 && numPistas == 2)) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE EDIFICIOS EN ESA CASILLA");
        }
        else if (!sonDos && (numCasas == 3 && numHoteles == 3 && numPiscinas == 3 && numPistas == 3)) {
            throw new NoEdificarException("ALCANZASTE EL MÁXIMO DE EDIFICIOS EN ESA CASILLA");
        }

        //// Comprobaciones extra de cada edificio
        try {
            condicionesEdificarExtra(jug, nombreEdificio(ID), numEdificios);
        } catch (NoEdificarException noEdificarException) {
            throw noEdificarException;
        }

    }

    // Condiciones para vender edificios
    private boolean posibleVender(Jugador jug, String parts[], Tablero tablero) throws NoVentaException {

        try
        {
            ArrayList<Edificio> edificios = jug.getEdificios();
            int tipoEdificio;
            boolean tienesEdificio = false;
            Casilla casilla = tablero.getCasilla(parts[2]);

            if (!(casilla instanceof Solar)) {
                throw new NoVentaException("¡AY! Esa casilla no es un solar\n");
            }

            // Ya sabemos que es un solar
            Solar solar = (Solar) casilla;

            // Comprobar si el jugador es propietario de la casilla, si no: false
            if (!tablero.getCasilla(parts[2]).getPropietario().getNombre().equals(jug.getNombre())) {
                throw new NoVentaException("¡AY! Esa casilla no es tuya");
            }

            if ((tipoEdificio = numEdificioNombre(parts[1])) < 0) {
                throw new NoVentaException("¡AY! El nombre del edificio se ha introducido incorrectamente");
            }

            int[] NumEdificios = solar.getNumEdificios();

            for (Edificio edificio : edificios) {
                if (nombreEdificio(edificio.ID).equals(parts[1])) {
                    tienesEdificio = true;
                    break;
                }
            }

            if (!tienesEdificio) {
                throw new NoVentaException("¡AY! No tienes ese edificio\n");
            }

            if (NumEdificios[tipoEdificio] < Integer.parseInt(parts[3])) {
                Juego.consola.imprimir("¡AVISO! No tienes tantas %s, solo tienes %d, no %d\n".formatted(parts[1], NumEdificios[tipoEdificio], Integer.parseInt(parts[3])));
                return true;
            }

            return false;

        } catch (NoVentaException ventaException){
            throw ventaException;
        }
    }

    // Vende el edificio
    public void venderEdificios(Jugador jug, String parts[], Tablero tablero)  {

        boolean maximoEdificios;
        int contador = 0;
        double valor = 0;
        Solar solar = (Solar) tablero.getCasilla(parts[2]);
        int[] NumEdificios = solar.getNumEdificios();
        int tipoEdificio = numEdificioNombre(parts[1]);

        try {
            maximoEdificios = posibleVender(jug, parts, tablero);
        }
        catch (NoVentaException ventaException){
            Juego.consola.imprimir(ventaException.getMessage());
            return;
        }

        // Itero con un while en vez de un for-each, porque al eliminar dentro del bucle un elemento del arraylist, se cambia el tamaño y es poco seguro
        Iterator<Edificio> iterador = jug.getEdificios().iterator();

        if (maximoEdificios) {
            // Vende todos los edificios el tipo seleccionado
            while (iterador.hasNext()) {
                Edificio edificio = iterador.next();
                if (nombreEdificio(edificio.ID).equals(parts[1])) {
                    valor = edificio.coste / 2;
                    jug.setFortuna(jug.getFortuna() + valor);
                    if(jug.getBancarrota()){
                        if(jug.getDeuda() -  jug.getFortuna() < 0) {
                            jug.setDeuda(0);
                            jug.setFortuna(jug.getDeuda() -  jug.getFortuna());
                            jug.setBancarrota(false);
                        }
                        else{
                            jug.setDeuda(jug.getDeuda() -  jug.getFortuna());
                            jug.setFortuna(0);
                        }
                    }
                    iterador.remove();
                    NumEdificios[tipoEdificio]--;
                    solar.eliminarEdificio(edificio);
                    contador++;
                }
            }
        } else {
            while (iterador.hasNext()) {
                Edificio edificio = iterador.next();
                // Si es el tipo de edificio y si no se ha llegado al número de edificios que se quieren vender
                if (nombreEdificio(edificio.ID).equals(parts[1]) && contador < Integer.parseInt(parts[3])) {
                    valor = edificio.coste / 2;
                    jug.setFortuna(jug.getFortuna() + valor);
                    iterador.remove();
                    NumEdificios[tipoEdificio]--;
                    solar.eliminarEdificio(edificio);
                    contador++;
                }
            }
        }
        Juego.consola.imprimir("""
                El jugador %s ha vendido %s %s(s) de %s por %s
                """.formatted(jug.getNombre(), contador, parts[1], parts[2], formato.format(valor * Integer.parseInt(parts[3]))));

        jug.printFortuna();

    }

    // Pagar alquiler de los edificios
    public void actualizarAlquilerConEdificios(Jugador arrendatario) {

        Solar solar = (Solar) arrendatario.getAvatar().getCasilla();
        Jugador propietario = solar.getPropietario();
        ArrayList<Edificio> edificios = propietario.getEdificios();

        if (solar.tieneEdificios())
            for (Edificio edificio : edificios)
                if (edificio.getSolar().getNombre().equals(solar.getNombre()))
                    solar.setAlquilerAct(solar.getAlquilerAct() + edificio.getMultiplicadorAlquiler() * solar.getAlquilerInicial());
    }

}


