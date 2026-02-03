package com.example.Monopoly.DinamicaJuego.app;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Random;

import com.example.Monopoly.DinamicaJuego.exceptions.NoDineroException;
import com.example.Monopoly.DinamicaJuego.exceptions.NoTratoException;
import com.example.Monopoly.DinamicaJuego.io.ConsolaNormal;
import com.example.Monopoly.ElementosJuego.Tablero;
import com.example.Monopoly.ElementosJuego.casillas.Casilla;
import com.example.Monopoly.ElementosJuego.casillas.Especial;
import com.example.Monopoly.ElementosJuego.edificios.Casa;
import com.example.Monopoly.ElementosJuego.edificios.Edificio;
import com.example.Monopoly.ElementosJuego.edificios.Hotel;
import com.example.Monopoly.ElementosJuego.edificios.Piscina;
import com.example.Monopoly.ElementosJuego.edificios.Pista;
import com.example.Monopoly.ElementosJuego.jugadores.Avatar;
import com.example.Monopoly.ElementosJuego.jugadores.Coche;
import com.example.Monopoly.ElementosJuego.jugadores.Esfinge;
import com.example.Monopoly.ElementosJuego.jugadores.Jugador;
import com.example.Monopoly.ElementosJuego.jugadores.Sombrero;
import com.example.Monopoly.ElementosJuego.jugadores.Trato;
import com.example.Monopoly.ElementosJuego.propiedades.Propiedad;
import com.example.Monopoly.ElementosJuego.propiedades.Solar;
import com.example.Monopoly.ElementosJuego.propiedades.Transporte;
import com.example.Monopoly.ElementosJuego.util.Constantes;
import com.example.Monopoly.ElementosJuego.util.Dado;

/**
 * Orquesta la partida: gestiona jugadores, tablero, turnos y comandos.
 */
public final class Juego implements Comando {

    // La declaramos pública y estática para que podamos acceder a sus métodos sin necesidad de instanciarla
    public static ConsolaNormal consola = new ConsolaNormal();

    private final ArrayList<Jugador> listaJugadores;
    private int turno;
    // Esto es para los IDs de los edificios
    private int numCasas;
    private int numHoteles;
    private int numPiscinas;
    private int numPistasDeporte;
    ////////////////////////////////////////
    private final ArrayList<Edificio> construccionesEdificadas;
    private final Jugador banca;
    private final Tablero tablero;
    private final Estadisticas estadisticas;
    private int IDtrato;

    // Constructor
    /**
     * Crea una nueva partida con banca, tablero y estadisticas iniciales.
     */
    public Juego() {
        listaJugadores = new ArrayList<>();
        consola = new ConsolaNormal();
        turno = -1;
        banca = new Jugador();
        tablero = new Tablero(banca);
        numCasas = 1;
        numHoteles = 1;
        numPiscinas = 1;
        numPistasDeporte = 1;
        construccionesEdificadas = new ArrayList<>();
        estadisticas = new Estadisticas();
        IDtrato = 1;
    }

    // Getters
    /**
     * @return lista de jugadores de la partida
     */
    public ArrayList<Jugador> getListaJugadores() {
        return listaJugadores;
    }
    //public int getTurno() { return turno; }
    //public Jugador getBanca() { return banca; }         //Lo pasamos como argumento. No se utiliza fuera de esta clase
    //public Tablero getTablero() { return tablero; }     //Lo pasamos como argumento. No se utiliza fuera de esta clase

    /**
     * @return jugador que tiene el turno o null si no hay jugadores
     */
    public Jugador getJugadorTurno() {
        if (turno != -1)
            return listaJugadores.get(turno);
        else
            return null;
    }

    //Setter
//    public void setNumCasas(){ numCasas += 1; }
//    public void setNumHoteles(){ numHoteles += 1; }
//    public void setNumPiscinas(){ numPiscinas += 1; }
//    public void setNumPistasDeporte(){ numPistasDeporte += 1; }
    //OTRAS FUNCIONES
    /**
     * Ejecuta un comando introducido por consola.
     * @param parts tokens del comando
     * @throws IllegalArgumentException si el comando no es valido
     */
    public void Comando(String[] parts) throws IllegalArgumentException {

        OUTER:
        switch (parts[0]) {
            case "fin" -> {
                if (parts.length == 1) consola.imprimir("Juego finalizado");
                else throw new IllegalArgumentException("Solo debe introducir: \"fin\"");
            }
            case "jugador" -> {
                if (parts.length == 1) ordenJugador();
                else throw new IllegalArgumentException("Solo debe introducir: \"jugador\"");
            }
            case "crear" -> {
                if (parts.length == 4) ordenCrear(parts);
                else throw new IllegalArgumentException("Debe introducir: \"crear jugador <nombre> <avatar>\"");
            }
            case "listar" -> {
                switch (parts.length) {
                    case 2 -> {
                        switch (parts[1]) {
                            case "jugadores" -> ordenListarJugadores();
                            case "avatares" -> ordenListarAvatares();
                            case "enventa" -> ordenListarEnventa();
                            case "edificios" -> ordenListarEdificios();
                            default -> throw new IllegalArgumentException("Comando erróneo. Debe ser: \"listar jugadores/avatares/enventa/edificios\"");
                        }
                        break OUTER;
                }
                    case 3 -> ordenListarEdificiosGrupo(parts[2]);
                    default -> throw new IllegalArgumentException("Comando erróneo. Las únicas órdenes válidas para listar son: \"listar jugadores/avatares/enventa\", o \"listar edificios <grupo>\" ");
                }
            }
            case "lanzar" -> {
                switch (parts.length) {
                    case 2 -> {
                        if (parts[1].equals("dados")) {
                            if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                            else ordenLanzarDados(0, consola);
                        }
                        else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"lanzar dados\"");
                    }
                    case 3 -> {
                        if (parts[1].equals("dados")) {
                            if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                            else ordenLanzarDados(Integer.parseInt(parts[2]), consola);
                        }
                        else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"lanzar dados\"");
                    }
                    default -> throw new IllegalArgumentException("Comando erróneo. Debe ser: \"lanzar dados\"");
                }
            }
            case "acabar" -> {
                if (parts.length == 2) {
                    if (parts[1].equals("turno")) {
                        if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                        else ordenAcabarTurno();
                    } else
                        throw new IllegalArgumentException("Comando erróneo. Debe ser: \"acabar turno\"");
                } else
                    throw new IllegalArgumentException("Comando erróneo. Debe ser: \"acabar turno\"");
            }
            case "salir" -> {
                if (parts.length == 2) {
                    if (parts[1].equals("carcel")) {
                        if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                        else {
                            try {
                                ordenSalirCarcel();
                            } catch (NoDineroException noDineroException){
                                consola.imprimir(noDineroException.getMessage());
                            }
                        }
                    }
                    else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"salir carcel\"");
                }
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"salir carcel\"");
            }
            case "describir" -> {
                switch (parts.length) {
                    case 3 -> {
                        switch (parts[1]) {
                            case "jugador" -> ordenDescribirJugador(parts[2]);
                            case "avatar" -> ordenDescribirAvatar(parts[2].charAt(0));  // 'parts' es un String, y 'charAt' lo convierte en char
                            default -> throw new IllegalArgumentException("Comando erróneo. Debe ser: \"describir jugador/avatar <nomJugador/letraAvatar>\"");
                        }
                    }
                    case 2 -> ordenDescribirCasilla(parts[1]);
                    default -> throw new IllegalArgumentException("Comando erróneo. Debe ser: \"describir <nomCasilla> o describir jugador/avatar <nomJugador/letraAvatar>\"");
                }
            }
            case "comprar" -> {
                if (parts.length == 2) {
                    if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                    else ordenComprarPropiedad(parts[1]);
                }
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"comprar <nomCasilla>\"");
            }
            case "edificar" -> {
                if (parts.length == 2)
                    if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                    else ordenEdificar(parts[1]);
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"edificar <nomCasilla>\"");
            }
            case "vender" -> {
                if (parts.length == 4) ordenVenderEdificios(parts);
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"vender <tipoEdificio> <nombreSolar> <numEdificios>\"");
            }
            case "ver" -> {
                if (parts.length == 2 && parts[1].equals("tablero")) ordenVerTablero(listaJugadores, tablero);
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"ver tablero\"");
            }
            case "bancarrota" -> {
                if (parts.length == 1) ordenBancarrota();
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"bancarrota\"");
            }
            case "hipotecar" -> {
                if (parts.length == 2) {
                    if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                    else ordenHipotecar(parts[1]);
                }
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"hipotecar <nomCasilla>\"");
            }
            case "deshipotecar" -> {
                if (parts.length == 2) ordenDeshipotecar(parts[1]);
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"deshipotecar <nomCasilla>\"");
            }
            case "cambiar" -> {
                if (parts.length == 2 && parts[1].equals("modo")) {
                    if (esEnBancarrota()) consola.imprimir("Debe saldar la deuda o declararse en bancarrota");
                    else ordenCambiarModo();
                }
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"cambiar modo\"");
            }
            case "estadisticas" -> {
                if (parts.length == 1) ordenEstadisticas();
                else if (parts.length == 2) ordenEstadisticasJug(parts[1]);
            }
            case "tratos" -> {
                if(parts.length == 1) ordenTratos();
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"tratos\"");
            }
            case "trato" -> {
                if(parts.length > 4){
                    try {
                        ordenTrato(parts);
                    } catch (NoTratoException noTratoException){
                        Juego.consola.imprimir(noTratoException.getMessage());
                    }
                }
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \n \"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <propiedadPedida>)\"\n" +
                        "\"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <dineroPedido>)\" \n \"trato <nomDestinatario>: cambiar (<dineroPropuesto>, <propiedadPedida>)\" \n" +
                        "\"trato <nomDestinatario>: cambiar (<propiedadPropuesta> y <dineroPropuesta>, <propiedadPedida>)\" \n \"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <propiedadPedida> y <dineroPedido>)\" \n " +
                        "\"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <propiedadPedida>) y noAlquiler (<propiedad>, <turnos>)\"");
            }
            case "aceptar" -> {
                if(parts.length == 2) ordenAceptarTrato(parts[1]);
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"aceptar <IDtrato>\"");
            }
            case "eliminar" -> {
                if(parts.length == 2) ordenEliminarTrato(parts[1]);
                else throw new IllegalArgumentException("Comando erróneo. Debe ser: \"eliminar <IDtrato>\"");
            }
            case "añadir" -> //$> añadir NUMERO
                anhadirFortuna(Double.parseDouble(parts[1]));
            case "quitar" -> //$> quitar NUMERO
                quitarFortuna(Double.parseDouble(parts[1]));
            default -> consola.imprimir("Orden desconocida");
        }
        // jugador
        // crear jugador <nombre> <letraAvatar>
        // -> Creas un jugador, indicando su nombre y la letra de su avatar
        //Indican en una lista los datos pedidos
        // lanzar dados
        // acabar turno
        // ->El jugador actual acaba su turno y por tanto el siguiente jugador pasa a ser el nuevo jugador actual
        // salir carcel
        // comprar <propiedad>
        //////////////////////////////////////////////////
        /////////////////////////////////////////////////
            }

    /* PARA FACILITAR LAS PRUEBAS */
    private void anhadirFortuna(double dinero){
        Jugador jug = getJugadorTurno();
        jug.setFortuna(jug.getFortuna() + dinero);
    }
    private void quitarFortuna(double dinero){
        Jugador jug = getJugadorTurno();
        jug.setFortuna(jug.getFortuna() - dinero);
    }

    // ÓRDENES DEL MENÚ

    // Formato para escribir doubles con 2 decimales
    DecimalFormat formato = new DecimalFormat("0.00");

    // Función para responder ante la orden "crear jugador Pedro coche"
    @Override
    /**
     * Crea un jugador con nombre y avatar.
     * @param parts tokens del comando
     */
    public void ordenCrear(String[] parts) {
        Especial salida = (Especial) tablero.getCasilla(0);
        if (listaJugadores.size() == 6) consola.imprimir("El numero máximo de jugadores es 6");
        else if (!parts[3].equals("Pelota") && !parts[3].equals("Esfinge") && !parts[3].equals("Coche") && !parts[3].equals("Sombrero"))
            consola.imprimir("ERROR. Debes introducir una ficha del Monopoly (Pelota, Esfinge, Coche o Sombrero)");
        else {
            if (parts.length != 4 || !parts[1].equals("jugador"))
                consola.imprimir("Comando erroneo. El formato de la orden es: $> crear jugador <nombre> <avatar>");
            else {
                char codigoNuevo = ' ';
                // Debemos asociarle una letra mayúscula no repetida, por lo tanto
                boolean repetido = true;
                while (repetido) {
                    Random random = new Random();
                    int ascii = random.nextInt(25) + 65;
                    codigoNuevo = (char) ascii;
                    repetido = false;
                    for (int i = 0; i < listaJugadores.size(); i++)
                        if (listaJugadores.get(i).getAvatar().getID() == codigoNuevo) repetido = true;
                }
                Jugador jug = new Jugador(parts[2], parts[3], codigoNuevo, salida.getDineroEspecial(), tablero);
                listaJugadores.add(jug);
                if (turno == -1) turno = 0;

                jug.describirJugador();
            }
        }
    }

    // Función que imprime los datos del jugador que tiene el turno
    @Override
    /**
     * Imprime la informacion del jugador en turno.
     */
    public void ordenJugador() {
        if (turno == -1)
            consola.imprimir("No hay jugadores");
        else {
            ArrayList<Jugador> lJug = getListaJugadores();
            Jugador jug = lJug.get(turno);
            jug.describirJugador();
        }
    }

    // Función que describe por pantalla los atributos del avatar
    @Override
    /**
     * Imprime la descripcion de un avatar por ID.
     * @param ID identificador del avatar
     */
    public void ordenDescribirAvatar(char ID) {
        String anuncio;
        ArrayList<Jugador> lJug = getListaJugadores();
        boolean encontrado = false;

        for(Jugador jugador : lJug){
            Avatar avatar = jugador.getAvatar();
            if (avatar.getID() == ID){
                anuncio = avatar.toString();
                consola.imprimir(anuncio);
                encontrado = true;
                break;
            }
        }
        if (!encontrado)
            throw new IllegalArgumentException("Ese avatar no existe");
    }

    // Función que describe por pantalla los atributos del jugador
    @Override
    /**
     * Imprime la descripcion de un jugador por nombre.
     * @param nombre nombre del jugador
     */
    public void ordenDescribirJugador(String nombre) throws IllegalArgumentException{

        String anuncio;
        ArrayList<Jugador> lJug = getListaJugadores();
        boolean encontrado = false;

        for(Jugador jugador : lJug){
            if (jugador.getNombre().equals(nombre)){
                anuncio = jugador.toString();
                consola.imprimir(anuncio);
                encontrado = true;
                break;
            }
        }
        if (!encontrado)
            throw new IllegalArgumentException("Ese jugador no existe");
    }

    // Función para listar a los jugadores que están en la partida
    @Override
    /**
     * Lista todos los jugadores de la partida.
     */
    public void ordenListarJugadores() {

        String anuncio;
        ArrayList<Jugador> lJug = getListaJugadores();
        for (Jugador jugador : lJug) {
            anuncio = jugador.toString();
            consola.imprimir(anuncio);
        }
    }

    // Función para listar a los avatares que están en la partida
    @Override
    /**
     * Lista todos los avatares de la partida.
     */
    public void ordenListarAvatares() {

        String anuncio;
        ArrayList<Jugador> lJug = getListaJugadores();
        for (Jugador jugador : lJug) {
            Avatar avatar = jugador.getAvatar();
            anuncio = avatar.toString();
            consola.imprimir(anuncio);
        }
    }

    // Función para listar todas las propiedades que se pueden comprar
    @Override
    /**
     * Lista las propiedades en venta (propietario BANCA).
     */
    public void ordenListarEnventa() {
        for (Propiedad casilla : tablero.getArrayPropiedades()) {
            if (!casilla.esCasillaEspecial(casilla.getNombre()) && casilla.getPropietario().getNombre().equals("BANCA")){
                if(casilla instanceof Solar)
                    consola.imprimir("""
                            {
                            Nombre: %s
                            Tipo: Solar
                            Valor: %s
                            }""".formatted(casilla.getColor() + casilla.getNombre() + Constantes.ANSI_RESET, formato.format(casilla.getPrecioAct())));
                else{
                    if(casilla instanceof Transporte)
                        consola.imprimir("""
                            {
                            Nombre: %s
                            Tipo: Transporte
                            Valor: %s
                            }""".formatted(casilla.getNombre(), formato.format(casilla.getPrecioAct())));
                    else
                        consola.imprimir("""
                            {
                            Nombre: %s
                            Tipo: Servicio
                            Valor: %s
                            }""".formatted(casilla.getNombre(), formato.format(casilla.getPrecioAct())));
                }
            }
        }
    }

    // Función para listar todos los edificios que hay construídos
    @Override
    /**
     * Lista los edificios construidos en la partida.
     */
    public void ordenListarEdificios(){
        for (Edificio edificio : construccionesEdificadas) {
            consola.imprimir("""
                {
                    id: %s
                    propietario: %s
                    casilla: %s
                    grupo: %s
                    coste: %s          \s
                }
                    """.formatted(edificio.getID(), edificio.getPropietario().getNombre(),
                    edificio.getSolar().getColor() + edificio.getSolar().getNombre() + Constantes.ANSI_RESET, edificio.getGrupo(),
                    formato.format(edificio.getCoste())));
        }
    }

    // Función para listar todos los edificios que hay construídos de un grupo
    @Override
    /**
     * Lista los edificios de un grupo de color concreto.
     * @param colorgrupo nombre del grupo
     */
    public void ordenListarEdificiosGrupo(String colorgrupo) { // Meter comprobación de que se mete un grupo válido (hashset)
        ArrayList<Solar> grupo = tablero.getGrupo().buscarGrupo(colorgrupo);
        for(Solar solar : grupo){
            tablero.getGrupo().toString(solar);
        }
    }

    // Función para pasar el turno
    @Override
    /**
     * Finaliza el turno y pasa al siguiente jugador.
     */
    public void ordenAcabarTurno() {

        Jugador antiguo = getJugadorTurno();
        if (antiguo.getAvatar().getTurnos_sin_tirar() > 0) {
            antiguo.getAvatar().setTurnos_sin_tirar(antiguo.getAvatar().getTurnos_sin_tirar() - 1);
            turno++;
            if (turno == listaJugadores.size()) turno = 0;
            // Si coche sacó dobles en su 4º tirada, se le quitó el modo avanzado para que vuelva a tirar, pero aquí se vuelve a activar
            if (antiguo.getAvatar().getEstuvoAvanzado())
                antiguo.getAvatar().setModo(true);

            antiguo.setContadorLanzamientos(0);
            antiguo.setDobles(true);
            antiguo.getAvatar().setRealizar_accion(true);

            Jugador actual = getJugadorTurno();
            consola.imprimir("""
                    {
                        El jugador actual es %s
                    }""".formatted(actual.getNombre()));
        }
        else if (antiguo.getContadorLanzamientos() == 0 && antiguo.getAvatar().getTurnos_sin_tirar()==0)
            consola.imprimir("Se deben lanzar los dados mínimo una vez");
        else if (antiguo.getDobles())
            consola.imprimir("Habían salido dobles; debes volver a tirar");
        else {
            turno++;
            if (turno == listaJugadores.size()) turno = 0;
            // Si coche sacó dobles en su 4º tirada, se le quitó el modo avanzado para que vuelva a tirar, pero aquí se vuelve a activar
            if (antiguo.getAvatar().getEstuvoAvanzado())
                antiguo.getAvatar().setModo(true);

            antiguo.setContadorLanzamientos(0);
            antiguo.setDobles(true);
            antiguo.getAvatar().setRealizar_accion(true);

            Jugador actual = getJugadorTurno();
            consola.imprimir("""
                    {
                        El jugador actual es %s
                    }""".formatted(actual.getNombre()));
        }
    }

    // Función para lanzar dados y mover al jugador a la casilla correspondiente
    @Override
    /**
     * Lanza los dados y mueve el avatar segun el resultado.
     * @param dadoManual valor forzado (0 para aleatorio)
     * @param consola consola para imprimir mensajes
     */
    public void ordenLanzarDados(int dadoManual, ConsolaNormal consola){

        Jugador jug = getJugadorTurno();

        // Gestión de los turnos sin pagar alquiler por un trato
        if (jug.getTurnosSinAlquiler().size() == jug.getPropiedadesNoPagasAlquiler().size()) {

            ArrayList<Integer> turnosSinAlquiler = jug.getTurnosSinAlquiler();
            ArrayList<Propiedad> noPagasAlquiler = jug.getPropiedadesNoPagasAlquiler();

            for (int i = 0; i < turnosSinAlquiler.size(); i++) {
                if (turnosSinAlquiler.get(i) != 0) {
                    turnosSinAlquiler.set(i, turnosSinAlquiler.get(i) - 1); // Resta 1 a los turnos
                    jug.setTurnosSinAlquiler(turnosSinAlquiler);
                    Juego.consola.imprimir("Te quedan " + jug.getTurnosSinAlquiler().get(i) + " turnos para que tengas que volver a pagar el alquiler de " + jug.getPropiedadesNoPagasAlquiler().get(i).getNombre());
                }
                else {
                    turnosSinAlquiler.remove(turnosSinAlquiler.get(i));
                    noPagasAlquiler.remove(noPagasAlquiler.get(i));
                }
            } 
        } else {
            Juego.consola.imprimir("Algo ha salido mal, hay distinto numero de TurnosSinAlquiler que propiedades NoPagasAlquiler");
        }
        if(jug.getAvatar().getTurnos_sin_tirar() > 0)
            consola.imprimir("Estás penalizado, debes esperar " + jug.getAvatar().getTurnos_sin_tirar() + " turno");
        else {
            if (jug.getDobles() || jug.getAvatar().getVolver_tirar()) {
                Dado dados = new Dado();
                if (dados.LanzarDados(jug, tablero, banca, dadoManual, listaJugadores, estadisticas) && !jug.getBancarrota())
                    consola.imprimir("Has sacado dobles, luego puedes volver a tirar");
                else jug.setDobles(false);

                ordenVerTablero(listaJugadores, tablero);
            }
            else consola.imprimir("En tu tirada no han salido dobles. No puedes volver a tirar");
        }
    }

    // Función para salir de la cárcel
    @Override
    /**
     * Gestiona la salida de la carcel (pagando o por reglas).
     * @throws NoDineroException si no puede pagar la salida
     */
    public void ordenSalirCarcel() throws NoDineroException {

        Jugador jug = getJugadorTurno();
        Especial salida = (Especial) tablero.getCasilla(0);
        double salario = salida.getDineroEspecial();
        double fortuna = jug.getFortuna();

        if((!jug.esEnCasilla("Cárcel")) || (!jug.getEncarcelado()))
            consola.imprimir("El avatar " + jug.getAvatar().getID() + " no se encuentra detenido en la cárcel. No puede ejecutar este comando");
        else if((jug.getFortuna() - salario * 0.25) < 0){
            throw new NoDineroException("El avatar " + jug.getAvatar().getID() + " no cuenta con el dinero suficiente para pagar la fianza", jug, jug.getFortuna() - salario * 0.25);
        }
        else{
            jug.setFortuna(fortuna - salario * 0.25);

            consola.imprimir(jug.getNombre() + " paga " + formato.format(salario * 0.25) + " y sale de la cárcel.");
            jug.setEncarcelado(false);
            jug.setContadorLanzamientos(jug.getContadorLanzamientos() + 1);
        }
    }

    // Describe la casilla que se especifique por línea de comandos
    @Override
    /**
     * Imprime la descripcion de una casilla por nombre.
     * @param nombreCasilla nombre de la casilla
     */
    public void ordenDescribirCasilla(String nombreCasilla) throws IllegalArgumentException{

        Casilla casilla = tablero.getCasilla(nombreCasilla);
        String anuncio;

        if(casilla == null) throw new IllegalArgumentException("El nombre de la casilla se ha introducido incorrectamente");
        else  {
            anuncio = casilla.toString(tablero, listaJugadores);
            consola.imprimir(anuncio);
        }
    }

    // Función para comprar una propiedad (casilla)
    @Override
    /**
     * Compra una propiedad por nombre si es posible.
     * @param parts nombre de la casilla
     */
    public void ordenComprarPropiedad(String parts) {

        Jugador jug = getJugadorTurno();
        Propiedad propiedad = (Propiedad) tablero.getCasilla(parts);

        // Comprobamos si el jugador no ha comprado otra casilla a lo largo de sus lanzamientos
        if(jug.getAvatar().getRealizar_accion()) {

            if (propiedad == null)
                throw new IllegalArgumentException("El nombre de la casilla introducida no es correcto");
            propiedad.comprar(jug, tablero, estadisticas, propiedad);

            if (jug.getAvatar() instanceof Coche && jug.getAvatar().getModo())
                jug.getAvatar().setRealizar_accion(false);
        }
        else
            consola.imprimir("El avatar " + jug.getAvatar().getID() + " ya no puede comprar más casillas en este turno");
    }

    // Función para visualizar el tablero
    @Override
    /**
     * Imprime el tablero en consola.
     * @param listaJugadores jugadores en partida
     * @param tablero tablero a mostrar
     */
    public void ordenVerTablero(ArrayList<Jugador> listaJugadores, Tablero tablero) {
        tablero.Imprimir(listaJugadores);
    }

    // Función para que el jugador que tiene el turno edifique en la casilla en la que está
    @Override
    /**
     * Edifica en el solar actual el tipo indicado.
     * @param tipoEdificio tipo de edificio
     */
    public void ordenEdificar(String tipoEdificio){

        Jugador jug = getJugadorTurno();

        Solar solar = (Solar) jug.getAvatar().getCasilla();
        double precioCasilla = solar.getPrecioInicial();
        int[] numEdificios = solar.getNumEdificios();

        switch (tipoEdificio) {
            case "casa" -> {
                Casa casa;
                switch (numEdificios[0]) {
                    case 0 -> {
                        casa = new Casa(tipoEdificio, numCasas, jug, precioCasilla * 0.6, 5);
                        numCasas = solar.edificar(jug, casa, tablero, numCasas, construccionesEdificadas);
                    }
                    case 1 -> {
                        casa = new Casa(tipoEdificio, numCasas, jug, precioCasilla * 0.6, 15);
                        numCasas = solar.edificar(jug, casa, tablero, numCasas, construccionesEdificadas);
                    }
                    case 2 -> {
                        casa = new Casa(tipoEdificio, numCasas, jug, precioCasilla * 0.6, 35);
                        numCasas = solar.edificar(jug, casa, tablero, numCasas, construccionesEdificadas);
                    }
                    case 3 -> {
                        casa = new Casa(tipoEdificio, numCasas, jug, precioCasilla * 0.6, 50);
                        numCasas = solar.edificar(jug, casa, tablero, numCasas, construccionesEdificadas);
                    }
                    default -> consola.imprimir("Ya tienes 4 casas no puedes edificar más. Puedes edificar un hotel");
                }
            }
            case "hotel" -> {
                Hotel hotel;
                hotel = new Hotel(tipoEdificio, numHoteles, jug, precioCasilla * 0.6, 70);
                numHoteles = solar.edificar(jug, hotel, tablero, numHoteles, construccionesEdificadas);
            }
            case "piscina" -> {
                Piscina piscina;
                piscina = new Piscina(tipoEdificio, numPiscinas, jug, precioCasilla * 0.4, 25);
                numPiscinas = solar.edificar(jug, piscina, tablero, numPiscinas, construccionesEdificadas);
            }
            case "pista" -> {
                Pista pista;
                pista = new Pista(tipoEdificio, numPistasDeporte, jug, solar.getPrecioAct() * 1.25, 25);
                numPistasDeporte = solar.edificar(jug, pista, tablero, numPistasDeporte, construccionesEdificadas);
            }
            default -> consola.imprimir("La edificación introducida no es correcta (opciones: casa, hotel, piscina, pista)");
        }
    }

    // Función para que el jugador que tiene el turno venda los edificios
    @Override
    /**
     * Vende edificios del jugador segun los parametros.
     * @param parts tokens del comando
     */
    public void ordenVenderEdificios(String parts[]) {

        Jugador jug = getJugadorTurno();
        ArrayList <Edificio> edificios = jug.getEdificios();

        if (!edificios.isEmpty()) {
            Edificio edificio = edificios.get(0);
            edificio.venderEdificios(jug, parts, tablero);
        }
        else
            consola.imprimir("¡AY! No tienes edificios para vender");
    }

    // Función para saber si un jugador está en bancarrota
    /**
     * @return true si el jugador actual esta en bancarrota
     */
    public boolean esEnBancarrota(){
        Jugador jug = getJugadorTurno();
        return jug.getBancarrota();
    }

    @Override
    /**
     * Declara bancarrota y transfiere propiedades/fortuna segun reglas.
     */
    public void ordenBancarrota(){
        Jugador jug = getJugadorTurno();

        Casilla destino = jug.getAvatar().getCasilla();

        if (!jug.getPropiedades().isEmpty()) {
                consola.imprimir("El jugador " + jug.getNombre() + " se declara EN BANCARROTA");
                consola.imprimir("El jugador " + destino.getPropietario().getNombre() + " se lleva todas tus propiedades");
                for (Propiedad propiedad : jug.getPropiedades()) {
                    propiedad.setPropietario(destino.getPropietario());
                    destino.getPropietario().añadirPropiedad(propiedad);
                }
                ArrayList<Propiedad> propiedades = new ArrayList<>();
                jug.setPropiedades(propiedades);
                jug.setBancarrota(false);
                jug.setDobles(false);
        }
        else if (jug.getFortuna() > 0)
        {
                consola.imprimir("El jugador " + jug.getNombre() + " se declara EN BANCARROTA");
                consola.imprimir("Como no tiene propiedades, el jugador " + destino.getPropietario().getNombre() + " se lleva toda su fortuna");
                destino.getPropietario().setFortuna(destino.getPropietario().getFortuna() + jug.getFortuna());
                jug.setFortuna(0);
                jug.printFortuna();
                if (!jug.getAvatar().getCasilla().getPropietario().getNombre().equals("BANCA"))
                    consola.imprimir("La fortuna de "+ destino.getPropietario().getNombre() + " es " + destino.getPropietario().getFortuna());
        }
        else {
            consola.imprimir("El jugador " + jug.getNombre() + " se declara EN BANCARROTA");
            consola.imprimir("Como no tiene forma de quitar la deuda, el juego para él llegó a su fin");
            int i = 0;
            for(Jugador jugador : listaJugadores){
                if(jugador == jug){
                    listaJugadores.remove(i);
                    break;
                }
                i++;
            }
        }
    }

    @Override
    /**
     * Cambia el modo de movimiento del avatar si es posible.
     */
    public void ordenCambiarModo(){
        Jugador jug = getJugadorTurno();

        if (jug.getContadorLanzamientos() > 0){
            consola.imprimir("Ya tiraste los dados, espera a acabar el turno para cambiar de modo");
            return;
        }
        if (jug.getAvatar() instanceof Esfinge || jug.getAvatar() instanceof Sombrero)
            consola.imprimir("Aún no está permitido cambiar el modo de estos avatares");

        else{
            if(!jug.getAvatar().getModo()) {
                consola.imprimir("El avatar " + jug.getAvatar().getID() + " que es " + jug.getAvatar().getClass().getSimpleName() + " ahora se moverá en modo avanzado");
                jug.getAvatar().setModo(true);
                jug.getAvatar().setEstuvoAvanzado(true);
            }
            else{
                consola.imprimir("El avatar " + jug.getAvatar().getID() + " que es " + jug.getAvatar().getClass().getSimpleName() + " ahora se moverá en modo normal");
                jug.getAvatar().setModo(false);
                jug.getAvatar().setEstuvoAvanzado(true);
            }
        }
    }

    // Mostrar estadísticas globales de la partida
    @Override
    /**
     * Calcula y muestra estadisticas globales de la partida.
     */
    public void ordenEstadisticas(){

        if (listaJugadores.isEmpty()) {
            consola.imprimir("La lista de jugadores no puede estar vacía");
            return;
        }

        String anuncio;

        // Establecer las estadísticas en el instante en el que se llama a la orden
        Jugador jug = estadisticas.calcularJugadorMasVecesDados(listaJugadores);
        estadisticas.setJugadorMasVecesDados(jug);

        jug = estadisticas.calcularJugadorMasVueltas(listaJugadores);
        estadisticas.setJugadorMasVueltas(jug);

        jug = estadisticas.calcularJugadorEnCabeza(listaJugadores);
        estadisticas.setJugadorEnCabeza(jug);

        Casilla casilla  = estadisticas.calcularCasillaMasFrecuentada(tablero);
        estadisticas.setCasillaMasFrecuentada(casilla);

        casilla  = estadisticas.calcularCasillaMasRentable(tablero);
        estadisticas.setCasillaMasRentable(casilla);
        String grupo = estadisticas.calcularGrupoMasRentable(tablero);
        estadisticas.setGrupoMasRentable(grupo);

        // Imprimimos las estadísticas
        anuncio = estadisticas.toString();
        consola.imprimir(anuncio);

    }

    // Mostrar estadísticas de un jugador
    @Override
    /**
     * Muestra estadisticas de un jugador por nombre.
     * @param nombreJug nombre del jugador
     */
    public void ordenEstadisticasJug(String nombreJug) {

        String anuncio;
        ArrayList<Jugador> lJug = getListaJugadores();
        boolean encontrado = false;

        for(Jugador jugador : lJug){
            if (jugador.getNombre().equals(nombreJug)){
                anuncio = jugador.toStringEstadisticas();
                consola.imprimir(anuncio);
                encontrado = true;
                break;
            }
        }
        if (!encontrado) throw new IllegalArgumentException("El nombre introducido no pertenece a un jugador de la partida. Debes escribir \"estadisticas <nombre_jugador>\"");
    }

    // Hipotecar una propiedad
    @Override
    /**
     * Hipoteca una casilla por nombre.
     * @param nomCasilla nombre de la casilla
     */
    public void ordenHipotecar(String nomCasilla){

        for(Propiedad casilla : tablero.getArrayPropiedades()){
            if(casilla.getNombre().equals(nomCasilla)){
                Jugador jug = getJugadorTurno();
                casilla.hipotecar(jug, casilla, banca);
                break;
            } else if(casilla.getNombre().equals("Obradoiro"))
                consola.imprimir("El nombre introducido no pertenece a una casilla");
        }
    }

    // Deshipotecar una propiedad
    @Override
    /**
     * Deshipoteca una casilla por nombre.
     * @param nomCasilla nombre de la casilla
     */
    public void ordenDeshipotecar(String nomCasilla){

        for(Propiedad casilla : tablero.getArrayPropiedades()){
            if(casilla.getNombre().equals(nomCasilla)){
                Jugador jug = getJugadorTurno();
                casilla.deshipotecar(jug, casilla);
                break;
            } else if(casilla.getNombre().equals("Obradoiro"))
                consola.imprimir("El nombre introducido no pertenece a una casilla");
        }
    }

    //TRATOS
    /**
     * Lista los tratos recibidos por el jugador actual.
     */
    public void ordenTratos(){
        Jugador jug = getJugadorTurno();
        if (jug.getTratosRecibidos().isEmpty()) {
            Juego.consola.imprimir("No te han propuesto ningún trato");
            return;
        }
        for(Trato trato : jug.getTratosRecibidos()){
            consola.imprimir("""
                    {
                       ID del trato: %s
                       Jugador proponente: %s
                       Trato: %s
                    }""".formatted(trato.getID(), trato.getProponente().getNombre(), trato.getTrato()));
        }
    }

    /**
     * Propone un trato segun el formato del comando.
     * @param parts tokens del comando
     * @throws NoTratoException si el trato no es valido
     */
    public void ordenTrato(String parts[]) throws NoTratoException{

        parts[1] = parts[1].substring(0, parts[1].length() - 1);
        Jugador jug = getJugadorTurno().obtenerJugador(parts[1], listaJugadores);

        if(jug == null) throw new NoTratoException("El jugador al que le propones el trato no existe");

        String cadena = "";
        for(int i = 2; i < parts.length; i++) cadena += parts[i] + " ";

        switch (parts.length){
            case 5 -> {
                //propiedad-propiedad, propiedad-dinero, dinero-propiedad
                // Primera parte del trato
                parts[3] = parts[3].substring(1, parts[3].length() - 1); //(propiedad,     (dinero,

                if(parts[3].matches("[0-9]+")){
                    double dinero = Double.parseDouble(parts[3]);

                    //Segunda parte del trato
                    parts[4] = parts[4].substring(0, parts[4].length() - 1); //propiedad)     dinero)

                    Propiedad propiedad = tablero.obtenerPropiedad(parts[4]);
                    if (propiedad == null) throw new NoTratoException("No puedes proponer dinero por dinero");

                    Trato trato = new Trato(getJugadorTurno(), jug, propiedad, dinero, IDtrato, Constantes.TRATO_DINERO_PROPIEDAD, cadena);
                    IDtrato = trato.proponerTrato(IDtrato);
                } else {
                    //Primera parte del trato
                    Propiedad propiedad1 = tablero.obtenerPropiedad(parts[3]);
                    if(propiedad1 == null) throw new NoTratoException("El trato no se ha realizado correctamente 1");

                    //Segunda parte del trato
                    parts[4] = parts[4].substring(0, parts[4].length() - 1); //propiedad)     dinero)

                    if(parts[4].matches("[0-9]+")){
                        double dinero = Double.parseDouble(parts[4]);
                        Trato trato = new Trato(getJugadorTurno(), jug, propiedad1, dinero, IDtrato, Constantes.TRATO_PROPIEDAD_DINERO, cadena);
                        IDtrato = trato.proponerTrato(IDtrato);
                    } else {
                        Propiedad propiedad2 = tablero.obtenerPropiedad(parts[4]);
                        if(propiedad2 == null) throw new NoTratoException("El trato no se ha realizado correctamente 2");

                        Trato trato = new Trato(getJugadorTurno(), jug, propiedad1, propiedad2, IDtrato, cadena);
                        IDtrato = trato.proponerTrato(IDtrato);
                    }
                }
            }
            case 7 -> {
                //propiedad_dinero-propiedad, propiedad-propiedad_dinero
                if(parts[4].equals("y")){ //(propiedad y dinero,
                    parts[3] = parts[3].substring(1, parts[3].length()); //(propiedad

                    Propiedad propiedad1 = tablero.obtenerPropiedad(parts[3]);
                    if (propiedad1 == null) throw new NoTratoException("La primera parte del trato debe ser una propiedad");

                    parts[5] = parts[5].substring(0, parts[5].length() - 1); //dinero,
                    if(!parts[5].matches("[0-9]+")) throw new NoTratoException("La segunda parte del trato debe ser dinero");
                    double dinero = Double.parseDouble(parts[5]);

                    parts[6] = parts[6].substring(0, parts[6].length() - 1); //propiedad)

                    Propiedad propiedad2 = tablero.obtenerPropiedad(parts[6]);
                    if (propiedad2 == null) throw new NoTratoException("La tercera parte del trato debe ser una propiedad");

                    Trato trato = new Trato(getJugadorTurno(), jug, propiedad1, propiedad2, dinero, IDtrato, Constantes.TRATO_DINEROPROPIEDAD_PROPIEDAD, cadena);
                    IDtrato = trato.proponerTrato(IDtrato);
                } else if(parts[5].equals("y")) { //dinero y propiedad)
                    parts[3] = parts[3].substring(1, parts[3].length() - 1); //(propiedad,

                    Propiedad propiedad1 = tablero.obtenerPropiedad(parts[3]);
                    if (propiedad1 == null) throw new NoTratoException("La primera parte del trato debe ser una propiedad");

                    Propiedad propiedad2 = tablero.obtenerPropiedad(parts[4]);
                    if (propiedad2 == null) throw new NoTratoException("La tercera parte del trato debe ser una propiedad");

                    parts[6] = parts[6].substring(0, parts[6].length() - 1); //dinero)

                    if(!parts[6].matches("[0-9]+")) throw new NoTratoException("La segunda parte del trato debe ser dinero");
                    double dinero = Double.parseDouble(parts[6]);

                    Trato trato = new Trato(getJugadorTurno(), jug, propiedad1, propiedad2, dinero, IDtrato, Constantes.TRATO_PROPIEDAD_DINEROPROPIEDAD, cadena);
                    IDtrato = trato.proponerTrato(IDtrato);
                } else throw new NoTratoException("El trato no se ha realizado correctamente");
            }
            case 9 -> {
                //propiedad-propiedad_noalquiler
                parts[3] = parts[3].substring(1, parts[3].length() - 1); //(propiedad,
                Propiedad propiedad1 = tablero.obtenerPropiedad(parts[3]);
                if (propiedad1 == null) throw new NoTratoException("La primera parte del trato debe ser una propiedad");

                parts[4] = parts[4].substring(0, parts[4].length() - 1); // propiedad)
                Propiedad propiedad2 = tablero.obtenerPropiedad(parts[4]);
                if (propiedad2 == null) throw new NoTratoException("La segunda parte del trato debe ser una propiedad");

                parts[7] = parts[7].substring(1, parts[7].length() - 1); // (propiedad,
                Propiedad propiedad3 = tablero.obtenerPropiedad(parts[7]);
                if (propiedad3 == null) throw new NoTratoException("Para no pagar alquiler, debe ser una propiedad");

                parts[8] = parts[8].substring(0, parts[8].length() - 1); //turnos)
                if (parts[8].matches("[0-9]+")) {
                    int turnos = Integer.parseInt(parts[8]);

                    Trato trato = new Trato(getJugadorTurno(), jug, propiedad1, propiedad2, propiedad3, turnos, IDtrato, cadena, Constantes.TRATO_PROPIEDADES_SINALQUILER);
                    IDtrato = trato.proponerTrato(IDtrato);
                } else throw new NoTratoException("Para no pagar alquiler, debes insertar los turnos deseados");
            }
            default -> consola.imprimir("Comando erróneo. Debe ser: \n \"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <propiedadPedida>)\"\n" +
                        "\"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <dineroPedido>)\" \n \"trato <nomDestinatario>: cambiar (<dineroPropuesto>, <propiedadPedida>)\" \n" +
                        "\"trato <nomDestinatario>: cambiar (<propiedadPropuesta> y <dineroPropuesta>, <propiedadPedida>)\" \n \"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <propiedadPedida> y <dineroPedido>)\" \n " +
                        "\"trato <nomDestinatario>: cambiar (<propiedadPropuesta>, <propiedadPedida>) y noAlquiler(<propiedad>, <turnos>)\"");
        }
    }

    /**
     * Acepta un trato por ID.
     * @param trato identificador del trato
     */
    public void ordenAceptarTrato(String trato){
        Jugador jug = getJugadorTurno();
        jug.aceptarTrato(trato);
    }
    /**
     * Elimina un trato propuesto por el jugador actual.
     * @param trato identificador del trato
     */
    public void ordenEliminarTrato(String trato){

        Jugador proponente = getJugadorTurno();
        Trato tratoPropuesto;

        if((tratoPropuesto = proponente.propusisteTrato(trato)) != null)
        {
            Jugador destinatario = tratoPropuesto.getDestinatario();
            proponente.eliminarTratoPropuesto(tratoPropuesto);
            destinatario.eliminarTratoRecibido(tratoPropuesto);
            Juego.consola.imprimir("Se ha eliminado el" + trato);
        }
        else consola.imprimir("No propusiste ese trato o ya lo aceptaron, por lo que no puedes eliminarlo.");
    }
}


