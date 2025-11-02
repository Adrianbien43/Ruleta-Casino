package ruletafrancesa;

import ruleta.Croupier;
import java.util.HashMap;
import java.util.ArrayList;

/**
 * La clase partida funicona como el tablero donde los jugadores participan
 * con la banaca
 * @author Adrian Bienvenido Morales Perdomo
 */
public class Partida {
    private ArrayList<Jugador> jugadores; //Una lista de Jugadores
    private Banca banca; //Un banca
    private Croupier croupier; //El coupier para crear la combinacion
    private HashMap<String, Object> resultadoActual; //Para gestionar las apuestas

    //Constructor simple para agregar Jugadores y poder jugar rondas.
    public Partida(Banca banca, Croupier croupier) {
        this.jugadores = new ArrayList<>();
        this.banca = banca;
        this.croupier = croupier;
    }

    
    //Metodo de la clase Partida
    // Este se ocupara de agregar a los jugadores a una lista
    public void agregarJugador(Jugador jugador) {
        jugadores.add(jugador);
        System.out.println(jugador.getNombreJugador()+ " entra al juego de la Ruleta");
    }

    /**
     * En esta parte es donde empiza la accion
     * Esta es la parte esta donde los hijos pueden moverse y seran controlados
     */
    public void jugarRonda() {
        synchronized(banca) {
            
            /**
             * En esta parte croupier, realiza 2 cositas:
             * 1º Comprueba Saldo de la banca
             * 2º Genera premio
             */
            resultadoActual = croupier.crearPremio();
            if (resultadoActual == null) {
                return;
            }
            
            //En esta parte pues guardamos por separado el numero y color.
            int numeroGanador = (Integer) resultadoActual.get("numero");
            String colorGanador = (String) resultadoActual.get("color");
            System.out.println("\n### RONDA NUEVA: " + numeroGanador + " " + colorGanador + " ###");
            
            //Comprobar todo
            if (numeroGanador == 0) {
                System.out.println("¡CERO, CERO! ¡TODO BUESTRO DINERO ES NUESTRO!");
                for (Jugador jugador : jugadores) {
                    if (jugador.getSaldoJugador()> 0) {
                        ManejoCero.manejorCero(banca, jugador, jugador.getApuesta());
                    }
                }
            } else {
                for (Jugador jugador : jugadores) {
                    if (jugador.getSaldoJugador()> 0) {
                        jugador.getApuesta().ejecutar(banca, jugador, resultadoActual);
                    }
                }
            }
        }
    }

    public boolean puedeContinuar() {
        if (banca.getSaldoBanca() <= 0) {
            return false;
        }
      
        for (Jugador jugador : jugadores) {
            if (jugador.getSaldoJugador()> 0) {
                return true;
            }
        }
        return false;
    }

    public void iniciarPartida() {
        System.out.println("Iniciando partida con " + jugadores.size() + " jugadores...");
        for (Jugador jugador : jugadores) {
            jugador.comenzarAJugar();
        }
    }

    //Esto es un comprobannte de quien sigue jugando
    public ArrayList<Jugador> getJugadoresActivos() {
        ArrayList<Jugador> activos = new ArrayList<>();
        for (Jugador jugador : jugadores) {
            if (jugador.estaActivo()) {
                activos.add(jugador);
            }
        }
        return activos;
    }

    //En esta parte 
    public ArrayList<Jugador> getJugadores() { 
        return jugadores; 
    }
    public Banca getBanca() { 
        return banca; 
    }
    public Croupier getCroupier() { 
        return croupier;
    }
    public HashMap<String, Object> getResultadoActual() {
        return resultadoActual; 
    }
}