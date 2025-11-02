package ruletafrancesa;

//Clase Banca -> Esto es para crear la Banca.
public class Banca {

    private String nombreBanca;
    private int saldoBanca;

    //Este es el contructor de la Banca
    public Banca(String nombre) {
        this.nombreBanca = nombre;
        this.saldoBanca = 50000;
    }

    
    //Estos son los metodos para el control del Saldo de la Banca.
    // Cuando requiere saber el saldo para realizar el premio
    public boolean puedePagar(int cantidad){
        return saldoBanca >= cantidad;
    }
    
    // Cuando tiene que restar "Pagar al jugador"
    public void restarSaldo(int cantidad){
        if(cantidad <= saldoBanca){
            saldoBanca -= cantidad;
        }
    }
    
    // Cuando GANA la Banca.
    public void sumarSaldo(int cantidad){
        saldoBanca += cantidad;
    }
    
    
    /** ################ Los Getter and Setter ################### */
    //Mostrar el nombre de la banca
    public String getNombreBanca() {
        return nombreBanca;
    }
    
    //Mostrar el saldo
    public int getSaldoBanca() {
        return saldoBanca;
    }

    //Para modificar el saldo
    public void setSaldoBanca(int saldoBanca) {
        this.saldoBanca = saldoBanca;
    }
    
}
