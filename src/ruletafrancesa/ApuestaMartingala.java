package ruletafrancesa; 

import java.util.HashMap;

public class ApuestaMartingala extends Apuesta{
    
    private int numeroApostado;
    private int apuestaActual;
    
    public ApuestaMartingala(int numero) {
        super();
        this.numeroApostado = numero;
        this.apuestaActual = apuestaBase;
    }

    @Override
    public boolean ejecutar(Banca banca, Jugador jugador, HashMap<String, Object> resultado) {
    
        int numeroGanador = (Integer) resultado.get("numero");
        
        if (jugador.getSaldoJugador() < apuestaActual){
            apuestaActual = apuestaBase;
            return false;
        }
        
        int premioPotencial = apuestaActual * 36;
        if (!banca.puedePagar(premioPotencial)){
            apuestaActual = apuestaBase;
            return false;
        }
        
        jugador.restarSaldo(apuestaActual);
        banca.sumarSaldo(apuestaActual);
        
        if (numeroGanador == numeroApostado && numeroGanador !=0 ) {
            
            int premio = apuestaActual * 36;
            banca.restarSaldo(premio);
            jugador.sumarSaldo(premio);
            System.out.println("Ojo " + jugador.getNombreJugador() + " PREMIO CON EL NUMERO "
            + numeroApostado + " su saldo es de " + jugador.getSaldoJugador());
            
            apuestaActual = apuestaBase;
            return true;
        } else {
         System.out.println("Mas suerte en la prosima " + jugador.getNombreJugador() 
            + " ahora tu saldo es de " + jugador.getSaldoJugador());
            
         
         siguienteApuestaConLimite();
         
            return false;         
        }
    }

    
    private void siguienteApuestaConLimite() {
        int limiteMaximo = 80; 
        if (apuestaActual < limiteMaximo) {
            apuestaActual *= 2;
            if (apuestaActual > limiteMaximo) {
                apuestaActual = limiteMaximo;
            }
        }
    }

    public void reseteaApuesta(){
        this.apuestaActual = apuestaBase;
    }
    
    
    @Override
    public String getTipo() {
        return "matingala";
    }

    @Override
    public int getApuestaActual() {
        return apuestaActual;
    }
}
