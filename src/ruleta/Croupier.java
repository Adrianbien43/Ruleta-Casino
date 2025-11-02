package ruleta;
import java.util.HashMap;
import ruletafrancesa.Banca;

/**
 * *
 * Esta clase sera la encargada de la creacion de los premios la idea esque
 * antes de crear un premio revisa si la banca tiene suficiente dinero para la
 * apuesta.
 */
public class Croupier {

    private String nombre;
    private Banca banca;
    private Ruleta ruleta;

    public Croupier(String nombre, Banca banca) {
        this.nombre = nombre;
        this.banca = banca;
        this.ruleta = Ruleta.crearRuleta("La Ruleta Bienve"); //El croupier tiene la ruleta
    }

    //Este metodo controla la ruleta y el dinero de la banca
    public HashMap<String, Object> crearPremio() {

        if (banca.getSaldoBanca() <= 0) {
            System.out.println("Croupier: Lo sientimos, la banca no cubre.");
            return null;
        }
        System.out.println("Crouìer gira la ruleta...");
        return ruleta.girarRuleta();
    }
    
}
