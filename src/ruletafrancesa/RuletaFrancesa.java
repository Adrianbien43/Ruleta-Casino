package ruletafrancesa;

import ruleta.Croupier;

public class RuletaFrancesa {

    /**
     * Esto es donde esta todo el programa inicial el main GRACIAS a la
     * estructura creada hay poco codigo.
     *
     * @param args
     * @author Adrian Bienvenido Morales Perdomo
     */
    public static void main(String[] args) {
        //Colocamos todo el codigo para arrancar nuestra juego
        System.out.println("### CASINO - RULETA FRANCESA ###"); // Esto es como el titulo.

        //Empezemos creando nuestra Banca
        Banca banca = new Banca("Banca Blanca");
        System.out.println(banca.getNombreBanca() + " Tesoro: " + banca.getSaldoBanca());

        /*
        En esta parte es importante figarte que al crear croupier este creara la ruleta
        todo esto gracias a la organizacion que tengo.
         */
        Croupier croupier = new Croupier("Paco el manitas: ", banca);
        // Se crea una partida que es el la que gestiona la lista de jugadores y las rondas.
        Partida partida = new Partida(banca, croupier);

        /**
         * En esta parte es donde metemos 4 jugadores por apuesta 12
         */
        // Jugadores en apuestan a un numero concreto
        partida.agregarJugador(new Jugador("Jugador1-Numero", new ApuestaNumero(7)));
        partida.agregarJugador(new Jugador("Jugador2-Numero", new ApuestaNumero(13)));
        partida.agregarJugador(new Jugador("Jugador3-Numero", new ApuestaNumero(21)));
        partida.agregarJugador(new Jugador("Jugador4-Numero", new ApuestaNumero(35)));

        // Jugadores en apuestan a par o impar
        partida.agregarJugador(new Jugador("Jugador5-Par", new ApuestaParImpar(true)));
        partida.agregarJugador(new Jugador("Jugador6-Impar", new ApuestaParImpar(false)));
        partida.agregarJugador(new Jugador("Jugador7-Par", new ApuestaParImpar(true)));
        partida.agregarJugador(new Jugador("Jugador8-Impar", new ApuestaParImpar(false)));

        // Jugadores en Martingala
        partida.agregarJugador(new Jugador("Jugador9-Martingala", new ApuestaMartingala(5)));
        partida.agregarJugador(new Jugador("Jugador10-Martingala", new ApuestaMartingala(11)));
        partida.agregarJugador(new Jugador("Jugador11-Martingala", new ApuestaMartingala(17)));
        partida.agregarJugador(new Jugador("Jugador12-Martingala", new ApuestaMartingala(29)));

        // Iniciamos la partida
        partida.iniciarPartida();

        // Hilo que controla las rondas de la ruleta
        new Thread(() -> {
            int ronda = 1;
            while (partida.puedeContinuar()) {
                try {
                    Thread.sleep(3000);
                    System.out.println("\n### RONDA " + ronda + " ###");
                    partida.jugarRonda();
                    ronda++;

                    if (ronda % 3 == 0) {
                        mostrarEstado(partida);
                    }

                } catch (InterruptedException e) {
                    break;
                }
            }

            System.out.println("\n### PARTIDA TERMINADA ###");
            System.out.println("Saldo final de la banca: " + banca.getSaldoBanca());
            mostrarEstadoFinal(partida);

            for (Jugador jugador : partida.getJugadores()) {
                jugador.detener();
            }

        }).start();
    }

    private static void mostrarEstado(Partida partida) {
        System.out.println("\n-- ESTADO ACTUAL --");
        System.out.println("Saldo banca: " + partida.getBanca().getSaldoBanca());

        int activos = 0;
        for (Jugador jugador : partida.getJugadores()) {
            System.out.println(jugador.getNombreJugador() + ": " + jugador.getSaldoJugador() + "€ - "
                    + (jugador.estaActivo() ? "ACTIVO" : "SIN DINERO"));
            if (jugador.estaActivo()) {
                activos++;
            }
        }
        System.out.println("Jugadores activos: " + activos + "/" + partida.getJugadores().size());
        System.out.println("---------------------------------------");
    }

    private static void mostrarEstadoFinal(Partida partida) {
        System.out.println("\n### RESULTADOS FINALES ###");
        for (Jugador jugador : partida.getJugadores()) {
            String resultado;
            if (jugador.getSaldoJugador() > 1000) {
                resultado = "GANADOR";
            } else {
                resultado = "PERDEDOR";
            }

            System.out.println(jugador.getNombreJugador() + ": "
                    + jugador.getSaldoJugador() + "€ - " + resultado);
        }
    }
}
