package ruletafrancesa;

import java.util.HashMap;

// La Clase apuesta de tipo Par o Impar
public class ApuestaParImpar extends Apuesta {

    private boolean apostarParIm; //Guarda el tipo de apuesta Par(true) o Impar(false)
    
    public ApuestaParImpar(boolean apostar) {
        super();
        this.apostarParIm = apostar;
    }
    
    //Metodos
    
    //Método principal para la apuesta
    @Override
    public boolean ejecutar(Banca banca, Jugador jugador, HashMap<String, Object> resultado) {
        
        int numeroGanador = (Integer) resultado.get("numero"); //Numero de la ruleta
        
        if (jugador.getSaldoJugador() < apuestaBase) {
            return false;
        }
        if (!banca.puedePagar(20)) {
            return false;
        }
        
        jugador.restarSaldo(apuestaBase);
        banca.sumarSaldo(apuestaBase);
        
        boolean gano = false;
        if(numeroGanador != 0){
            if(apostarParIm && numeroGanador % 2 == 0){
                gano = true;
            } else if(!apostarParIm && numeroGanador %2 == 1){
                gano = true;
            }  
        }
        
        if (gano){
            int premio = 20;
            banca.restarSaldo(premio);
            jugador.sumarSaldo(premio);
            
            System.out.println("Ojo " + jugador.getNombreJugador() + " PREMIO CON EL NUMERO "
            + apostarParIm + " su saldo es de " + jugador.getSaldoJugador());
            
            return true;
        } else {
            System.out.println("Mas suerte en la prosima " + jugador.getNombreJugador() 
            + " ahora tu saldo es de " + jugador.getSaldoJugador());
            
            return false;
        }
        
    }
    
    @Override
    public String getTipo() {
        return "parImpar";
    }
    
    @Override
    public int getApuestaActual() {
        return apuestaBase;
    }
    
}
