package ruletafrancesa;

//Clase Jugadores -> Creada para crear los hilos simulando los jugadores.
public class Jugador implements Runnable {

    private String nombreJugador;
    private int saldoJugador;
    private Apuesta apuesta;
    private Thread hilo;

    /*
    Contructor donde creamos a los jugadores 
    con un saldo inicial de 1000
     */
    public Jugador(String nombre, Apuesta apuesta) {

        this.nombreJugador = nombre;
        this.saldoJugador = 1000; //inicializamos saldo con 1000
        this.apuesta = apuesta;
        this.hilo = new Thread(this, nombre);
    }

    //Creacion del codigo que ejecutara el hijo
    @Override
    public void run() {
        System.out.println(getNombreJugador() + " ha jugar. Saldo: "
                + getSaldoJugador() + " voy por: " + apuesta.getTipo());

        try {
            while (!hilo.isInterrupted()) {
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
        }

        System.out.println("Yo " + getNombreJugador() + " termino. Saldo: " + getSaldoJugador());
    }

    //Los Getter and Setter
    //Mostrar el nombre
    public String getNombreJugador() {
        return nombreJugador;
    }

    //Mostrar el saldo
    public int getSaldoJugador() {
        return saldoJugador;
    }

    //modificar saldo
    public void setSaldo(int saldo) {
        this.saldoJugador = saldo;
    }

    public Apuesta getApuesta() {
        return apuesta;
    }

    public Thread getHilo() {
        return hilo;
    }

    //Para modificar el saldo del jugador
    //Sumar
    public void sumarSaldo(int cantidad) {
        this.saldoJugador += cantidad;
    }

    //Restar
    public void restarSaldo(int cantidad) {
        this.saldoJugador -= cantidad;
    }

    //Metodos para el hilo
    public void comenzarAJugar() {
        hilo.start();
    }

    public void detener() {
        hilo.interrupt();
    }

    public boolean estaActivo() {
        return hilo.isAlive() && saldoJugador > 0;
    }

}
