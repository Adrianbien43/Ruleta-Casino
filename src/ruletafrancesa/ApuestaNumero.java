package ruletafrancesa;

import java.util.HashMap;

// Esta es mi clase para controlar el tipo de apuesta de un numero
public class ApuestaNumero extends Apuesta {

    private int numeroApostado; // el numero elegido por el jugador.

    //Estes es el contructor
    public ApuestaNumero(int numero) {
        super(); //Esto lo unico que llama al contructor padre de que la apuesta es de 10€
        this.numeroApostado = numero; //Para guardar el numero del jugador
    }

    //En esta parte implementamos todos los metodos heredados.
    
    @Override
    public boolean ejecutar(Banca banca, Jugador jugador, HashMap<String, Object> resultado) {
        int numeroGanador = (Integer) resultado.get("numero");

        /**
         * Esto controla varias cositas...
         */
        
        // Si el juagador no tiene el suficiente dinero.
        if (jugador.getSaldoJugador() < apuestaBase) {
            return false;
        }
        
        // Si la Banca no puede pagar pues no se puede ejecutar.
        if (!banca.puedePagar(360)) {
            return false;
        }

        // Se resta el dinero de la apuesta si recuerda esto esta en el padre 10€.
        jugador.restarSaldo(apuestaBase);
        // Esto se suma a la Banca.
        banca.sumarSaldo(apuestaBase);

        /**
         * Esto es la parte mas critica ya que es necesario comprobar si el jugador
         * GANA O PIERDE... Saldra un mensaje a cada uno de los casos.
         */
        
        if (numeroGanador == numeroApostado && numeroGanador != 0) {
            int premio = 360; //Preparamos el dinero
            banca.restarSaldo(premio); // Esto es para que la banca lo pague.
            jugador.sumarSaldo(premio); //Necesitamos esto para que el jugador reciva el premio.
            System.out.println("Ojo " + jugador.getNombreJugador() + " PREMIO CON EL NUMERO "
            + numeroApostado + " su saldo es de " + jugador.getSaldoJugador());
            
            return true; //Gana el Jugador
        } else {
            System.out.println("Mas suerte en la prosima " + jugador.getNombreJugador() 
            + " ahora tu saldo es de " + jugador.getSaldoJugador());
            return false; //pierde
        }

    }

    //Esto lo utilizaremso para identificar el tipo de apuesta
    @Override
    public String getTipo() {
        return "Numero";
    }

    // Necesario para obtener la apuesta actual.
    @Override
    public int getApuestaActual() {
        return apuestaBase;
    }

}
