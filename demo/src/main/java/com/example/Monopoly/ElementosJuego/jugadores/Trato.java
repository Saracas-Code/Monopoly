package com.example.Monopoly.ElementosJuego.jugadores;

import com.example.Monopoly.DinamicaJuego.app.Juego;
import com.example.Monopoly.DinamicaJuego.exceptions.NoTratoException;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.util.Constantes;
import java.util.ArrayList;

public final class Trato {

    private String ID;
    private Jugador proponente;
    private Jugador destinatario;
    private Propiedad propiedadPropuesta;
    private Propiedad propiedadPedida;
    private final Propiedad propiedadNoAlquiler;
    private int turnosSinAlquiler;
    private final double precio;
    private int tipoTrato;
    private final String trato;

    //Trato entre propiedades
    public Trato (Jugador proponente, Jugador destinatario, Propiedad prop1, Propiedad prop2, int numID, String trato){
        ID = "trato" + numID;
        this.tipoTrato = Constantes.TRATO_PROPIEDADES;
        this.proponente = proponente;
        this.destinatario = destinatario;
        propiedadPropuesta = prop1;
        propiedadPedida = prop2;
        propiedadNoAlquiler = null;
        precio = 0;
        this.trato = trato;
    }

    //Trato entre propiedades y dinero
    public Trato(Jugador proponente, Jugador destinatario, Propiedad prop1, double dinero, int numID, int tipoTrato, String trato){
        ID = "trato" + numID;
        this.tipoTrato = tipoTrato;
        this.proponente = proponente;
        this.destinatario = destinatario;
        switch (tipoTrato) {
            case Constantes.TRATO_PROPIEDAD_DINERO -> {
                propiedadPropuesta = prop1;
                propiedadPedida = null;
            }
            case Constantes.TRATO_DINERO_PROPIEDAD -> {
                propiedadPropuesta = null;
                propiedadPedida = prop1;
            }
        }

        propiedadNoAlquiler = null;
        precio = dinero;
        this.trato = trato;
    }

    //Trato entre propiedades y dinero y propiedades
    public Trato(Jugador proponente, Jugador destinatario, Propiedad prop1, Propiedad prop2, double dinero, int numID, int tipoTrato, String trato){
        ID = "trato" + numID;
        this.tipoTrato = tipoTrato;
        this.proponente = proponente;
        this.destinatario = destinatario;
        propiedadPropuesta = prop1;
        propiedadPedida = prop2;
        propiedadNoAlquiler = null;
        precio = dinero;
        this.trato = trato;
    }

    // Trato entre propiedad y propiedad y no pagar alquiler durante x turnos
    public Trato(Jugador proponente, Jugador destinatario, Propiedad prop1, Propiedad prop2, Propiedad noAlquiler, int turnos, int numID, String trato, int tipoTrato) {
        ID = "trato" + numID;
        this.tipoTrato = Constantes.TRATO_PROPIEDADES_SINALQUILER;
        this.proponente = proponente;
        this.destinatario = destinatario;
        propiedadPropuesta = prop1;
        propiedadPedida = prop2;
        propiedadNoAlquiler = noAlquiler;
        turnosSinAlquiler = turnos;
        precio = 0;
        this.trato = trato;
        this.tipoTrato = tipoTrato;

    }

    // Getters
    public Jugador getProponente() { return proponente; }
    public Jugador getDestinatario() { return destinatario; }
    public Propiedad getPropiedadPropuesta() { return propiedadPropuesta; }
    public Propiedad getPropiedadPedida() { return propiedadPedida; }
    public Propiedad getPropiedadNoAlquiler() {
        return propiedadNoAlquiler;
    }
    public double getPrecio() { return precio; }
    public String getID() { return ID; }
    public String getTrato() { return trato; }

    // Setters
//    public void setDestinatario(Jugador destinatario) {this.destinatario = destinatario;}
//    public void setPrecio(double precio) {this.precio = precio;}
//    public void setPropiedadNoAlquiler(Propiedad propiedadNoAlquiler) {this.propiedadNoAlquiler = propiedadNoAlquiler;}
//    public void setPropiedadPedida(Propiedad propiedadPedida) {this.propiedadPedida = propiedadPedida;}
//    public void setPropiedadPropuesta(Propiedad propiedadPropuesta) {this.propiedadPropuesta = propiedadPropuesta;}
//    public void setProponente(Jugador proponente) {this.proponente = proponente;}
//    public void setTrato(String trato) { this.trato = trato; }

    /* El parámetro aceptando:
    * 0: Se está proponiendo el trato
    * 1: Se está aceptando el trato
    * */
    private void puedeTrato(int flag) throws NoTratoException {

        switch (tipoTrato) {
            case Constantes.TRATO_PROPIEDADES -> {
                if (!propiedadPropuesta.perteneceAJugador(proponente)) { throw new NoTratoException("La propiedad propuesta no te pertenece");}
                if (!propiedadPedida.perteneceAJugador(destinatario)) { throw new NoTratoException("La propiedad destino no le pertenece a " + destinatario.getNombre());}
            }

            case Constantes.TRATO_PROPIEDAD_DINERO -> {
                if (!propiedadPropuesta.perteneceAJugador(proponente)) { throw new NoTratoException("La propiedad propuesta no te pertenece"); }
                if (flag == 0 && (destinatario.getFortuna() - precio) < 0) { Juego.consola.imprimir(destinatario.getNombre() + " TODAVÍA no tiene el dinero suficiente para el trato. Tendrá que esperar a tener el dinero para aceptarlo"); }
                if (flag == 1 && (destinatario.getFortuna() - precio) < 0) { throw new NoTratoException(destinatario.getNombre() + " TODAVÍA no tiene el dinero suficiente para el trato. Consigue el dinero necesario para poder aceptarlo"); }
            }

            case Constantes.TRATO_DINERO_PROPIEDAD -> {
                if ((proponente.getFortuna() - precio) < 0) { throw new NoTratoException(destinatario.getNombre() + " no tiene el dinero suficiente para proponer el trato");}
                if (!propiedadPedida.perteneceAJugador(destinatario)) { throw new NoTratoException("La propiedad destino no le pertenece a " + destinatario.getNombre()); }
            }

            case Constantes.TRATO_PROPIEDAD_DINEROPROPIEDAD -> {
                if (!propiedadPropuesta.perteneceAJugador(proponente)) { throw new NoTratoException("La propiedad propuesta no te pertenece"); }
                if (!propiedadPedida.perteneceAJugador(destinatario)) { throw new NoTratoException("La propiedad destino no le pertenece a " + destinatario.getNombre()); }
                if (flag == 0 && (destinatario.getFortuna() - precio) < 0) { Juego.consola.imprimir(destinatario.getNombre() + " TODAVÍA no tiene el dinero suficiente para el trato. Tendrá que esperar a tener el dinero para aceptarlo"); }
                if (flag == 1 && (destinatario.getFortuna() - precio) < 0) { throw new NoTratoException(destinatario.getNombre() + " TODAVÍA no tiene el dinero suficiente para el trato. Consigue el dinero necesario para poder aceptarlo"); }
            }

            case Constantes.TRATO_DINEROPROPIEDAD_PROPIEDAD -> {
                if (!propiedadPropuesta.perteneceAJugador(proponente)) { throw new NoTratoException("La propiedad propuesta no te pertenece"); }
                if ((proponente.getFortuna() - precio) < 0) { throw new NoTratoException(destinatario.getNombre() + " no tiene el dinero suficiente para proponer el trato"); }
                if (!propiedadPedida.perteneceAJugador(destinatario)) { throw new NoTratoException("La propiedad destino no le pertenece a " + destinatario.getNombre()); }
            }

            case Constantes.TRATO_PROPIEDADES_SINALQUILER -> {
                if (!propiedadPropuesta.perteneceAJugador(proponente)) { throw new NoTratoException("La propiedad propuesta no te pertenece"); }
                if (!propiedadPedida.perteneceAJugador(destinatario)) { throw new NoTratoException("La propiedad destino no le pertenece a " + destinatario.getNombre()); }
                if (turnosSinAlquiler <= 0) { throw new NoTratoException ("No puedes introducir ese número de turnos"); }
            }
        }
    }

    // Proponer trato entre dos propiedades
    public int proponerTrato(int IDTrato) {

        try { puedeTrato(0); }
        catch (NoTratoException noTratoException) {
            Juego.consola.imprimir(noTratoException.getMessage());
            return IDTrato;
        }

        switch (tipoTrato) {
            case Constantes.TRATO_PROPIEDADES -> Juego.consola.imprimir(destinatario.getNombre() + ", ¿te doy " + propiedadPropuesta.getNombre() + " y tú me das " + propiedadPedida.getNombre() + "?");
            case Constantes.TRATO_PROPIEDAD_DINERO -> Juego.consola.imprimir(destinatario.getNombre() + ", ¿te doy " + propiedadPropuesta.getNombre() + " y tú me das " + precio + "€?");
            case Constantes.TRATO_DINERO_PROPIEDAD -> Juego.consola.imprimir(destinatario.getNombre() + ", ¿te doy " + precio + "€ y tú me das " + propiedadPedida.getNombre() + "?");
            case Constantes.TRATO_PROPIEDAD_DINEROPROPIEDAD -> Juego.consola.imprimir(destinatario.getNombre() + ", ¿te doy " + propiedadPropuesta.getNombre() + " y tú me das " + propiedadPedida.getNombre() + " y " + precio + "€?");
            case Constantes.TRATO_DINEROPROPIEDAD_PROPIEDAD -> Juego.consola.imprimir(destinatario.getNombre() + ", ¿te doy " + propiedadPropuesta.getNombre() + " y " + precio + " y tú me das " + propiedadPedida.getNombre());
            case Constantes.TRATO_PROPIEDADES_SINALQUILER -> Juego.consola.imprimir(destinatario.getNombre() + ", ¿te doy " + propiedadPropuesta.getNombre() + " y tú me das " + propiedadPedida.getNombre() + " y no pago alquiler en " + propiedadNoAlquiler.getNombre() + " durante " + turnosSinAlquiler + " turnos?");
            default -> Juego.consola.imprimir("Algo ha salido mal, no ha entrado en ningún trato");
        }

        destinatario.añadirTrato(this);
        proponente.añadirTratoPropuesto(this);
        IDTrato++;

        return IDTrato;
    }

    private void intercambiarPropiedad (Propiedad prop, Jugador nuevoprop, Jugador viejoprop) {

        prop.setPropietario(nuevoprop);
        nuevoprop.añadirPropiedad(prop);
        viejoprop.quitarPropiedad(prop);

    }

    public void aceptarTrato () {

        try { puedeTrato(1); }
        catch (NoTratoException noTratoException) {
            Juego.consola.imprimir(noTratoException.getMessage());
            return;
        }

        switch (tipoTrato) {
            case Constantes.TRATO_PROPIEDADES -> {
                intercambiarPropiedad(propiedadPedida, proponente, destinatario);
                intercambiarPropiedad(propiedadPropuesta, destinatario, proponente);

                Juego.consola.imprimir("Se ha aceptado el siguiente trato con " + proponente.getNombre() + ": le doy " + propiedadPedida.getNombre() + " y " + proponente.getNombre() + " me da " + propiedadPropuesta.getNombre());
            }
            case Constantes.TRATO_DINERO_PROPIEDAD -> {
                proponente.setFortuna(proponente.getFortuna() - precio);
                destinatario.setFortuna(destinatario.getFortuna() + precio);

                intercambiarPropiedad(propiedadPedida, proponente, destinatario);

                Juego.consola.imprimir("Se ha aceptado el siguiente trato con " + proponente.getNombre() + ": le doy " + propiedadPedida.getNombre() + " y " + proponente.getNombre() + " me da " + precio);
            }
            case Constantes.TRATO_PROPIEDAD_DINERO -> {
                intercambiarPropiedad(propiedadPropuesta, destinatario, proponente);

                destinatario.setFortuna(destinatario.getFortuna() - precio);
                proponente.setFortuna(proponente.getFortuna() + precio);

                Juego.consola.imprimir("Se ha aceptado el siguiente trato con " + proponente.getNombre() + ": le doy " + precio + " y " + proponente.getNombre() + " me da " + propiedadPropuesta.getNombre());
            }
            case Constantes.TRATO_PROPIEDAD_DINEROPROPIEDAD -> {
                intercambiarPropiedad(propiedadPedida, proponente, destinatario);
                intercambiarPropiedad(propiedadPropuesta, destinatario, proponente);

                destinatario.setFortuna(destinatario.getFortuna() - precio);
                proponente.setFortuna(proponente.getFortuna() + precio);

                Juego.consola.imprimir("Se ha aceptado el siguiente trato con " + proponente.getNombre() + ": le doy " + propiedadPedida.getNombre() + " y " + precio + " y " + proponente.getNombre() + " me da " + propiedadPropuesta.getNombre());
            }
            case Constantes.TRATO_DINEROPROPIEDAD_PROPIEDAD -> {
                intercambiarPropiedad(propiedadPedida, proponente, destinatario);
                intercambiarPropiedad(propiedadPropuesta, destinatario, proponente);

                destinatario.setFortuna(destinatario.getFortuna() + precio);
                proponente.setFortuna(proponente.getFortuna() - precio);

                Juego.consola.imprimir("Se ha aceptado el siguiente trato con " + proponente.getNombre() + ": le doy " + propiedadPedida.getNombre() + " y " + proponente.getNombre() + " me da " + propiedadPropuesta.getNombre() + " y " + precio);
            }
            case Constantes.TRATO_PROPIEDADES_SINALQUILER -> {
                intercambiarPropiedad(propiedadPedida, proponente, destinatario);
                intercambiarPropiedad(propiedadPropuesta, destinatario, proponente);

                ArrayList<Propiedad> PropNoPagas = destinatario.getPropiedadesNoPagasAlquiler();
                ArrayList<Integer> turnosNoPagas = destinatario.getTurnosSinAlquiler();

                // Caso en el que la propiedad en la que no se va a pagar el alquiler ya se ha propuesto antes
                if (PropNoPagas.contains(propiedadNoAlquiler)) {
                    int posicion = PropNoPagas.indexOf(propiedadNoAlquiler);
                    turnosNoPagas.set(posicion, turnosNoPagas.get(posicion) + turnosSinAlquiler); // Le suma los turnos a los ya establecidos
                }
                // Si es una propiedad nueva
                else {
                    turnosNoPagas.add(turnosSinAlquiler);
                    PropNoPagas.add(propiedadNoAlquiler);
                }

                // Se actualiza en el jugador
                destinatario.setTurnosSinAlquiler(turnosNoPagas);
                destinatario.setPropiedadesNoPagasAlquiler(PropNoPagas);

                Juego.consola.imprimir("Se ha aceptado el siguiente trato con " + proponente.getNombre() + ": le doy " + propiedadPedida.getNombre() + " y no paga alquiler en mi propiedad (" + propiedadNoAlquiler.getNombre() +") durante " + turnosSinAlquiler + " turnos y " + proponente.getNombre() + " me da " + propiedadPropuesta.getNombre());
            }
        }

        destinatario.eliminarTratoRecibido(this);
        proponente.eliminarTratoPropuesto(this);
    }
}


