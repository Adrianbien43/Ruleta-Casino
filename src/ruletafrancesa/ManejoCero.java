package ruletafrancesa;

//Esta clase la utilizare para controlar el 0 de la ruleta
public class ManejoCero {
    
    //Creamos un metodo estatico para llamar sin crear el objeto.
    public static void manejorCero(Banca banca, Jugador jugador, Apuesta apuesta){
        int todoTuDinero = jugador.getSaldoJugador(); //Guardara el dinero del Jugador
        
        /**
         * Esto es una comprobacion necesaria.
         * Si el usario no tiene dinero pues nada.
         * pero si tiene, le cogeromos su dinero y se lo anadiremos a la banca
         */
        if (todoTuDinero > 0){
            jugador.setSaldo(0);
            banca.sumarSaldo(todoTuDinero);
            System.out.println("Lo sentimos mucho " + jugador.getNombreJugador()
            + " perdistes TODO " + todoTuDinero);
        }   
    }
}