package ruleta;

//Clase para crear la ruleta Francesa...
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * La clase {@code Ruleta} representa una ruleta francesa.
 * <p>
 * Se encarga de generar los numeros del 0 al 36, asignarles un color (verde,
 * rojo o negro), y simular el giro de la ruleta devolviendo el numero y color
 * ganadores.
 * </p>
 *
 * @author Adrián Bienvenido Morales Perdomo
 * @version 2.0.1
 */
//Clase Ruleta -> Esta creara la ruleta y la apuesta
public class Ruleta {
    /** Nombre de la ruleta */
    private String nombre; //Para el nombre.
    /** Arreglo que contiene los numeros de la ruleta (0 a 36).*/
    private int[] numeros = new int[37]; //Para el tamaño.
    //Esto lo utilizaremos para asignar.
    private String[] colores = {"verde", "rojo", "negro"}; // Colores.
    private HashMap<String, ArrayList<Integer>> posicionNumerosRuleta = new HashMap<>(); //Numeros.

    
    /**
     * Este es el contructor para la creacion de la ruleta 0 al 36
     */
    Ruleta(String nombre) {
        this.nombre = nombre; //Nombre
        // Inicializar listas a cada color
        for (String color : colores) {
            posicionNumerosRuleta.put(color, new ArrayList<>()); //un color para cada lista
        }
        //LLamos al metodo para crear la estructura real
        estructuraRealRuleta();
    }
    
    //Este metodo es para crear la ruleta:
    static Ruleta crearRuleta(String nombre){
        return new Ruleta(nombre);
    }
    

    /** Necesito un metodo para la estructura real de la ruleta */
    private void estructuraRealRuleta() {
        //Color verde al 0
        posicionNumerosRuleta.get("verde").add(0);

        //Color rojo los numeros como son..
        int[] numerosRojos = {1, 3, 5, 7, 9, 12, 14, 16, 18, 19, 21, 23, 25, 27, 30, 32, 34, 36};
        for (int numero : numerosRojos) {
            posicionNumerosRuleta.get("rojo").add(numero);
        }

        // Esto es para todos los numero de color negro menos el 0
        for (int i = 1; i <= 36; i++) {
            if (!posicionNumerosRuleta.get("rojo").contains(i)) {
                posicionNumerosRuleta.get("negro").add(i);
            }
        }
    }

    //Esto es un metodo para mostrar informacion del objeto creado...
    public void mostrarRuleta() {
        System.out.println("Nombre: " + this.nombre);
        posicionNumerosRuleta.forEach((color, num) -> {
            System.out.println("Color: " + color + " Numeros: " + num);
        });
    }

    /**
     * Esto en verdad tiene la misma logica mas omenos del constructor Genera
     * aleatoriamente un número del 0 al 36, determina su color y lo devuelve en
     * un {@code HashMap}.
     */
    //Creamos el metodo para encontrar el color
    private String encontrarColor(int numero) {
        for (String color : posicionNumerosRuleta.keySet()) {
            if (posicionNumerosRuleta.get(color).contains(numero)) {
                return color;
            }
        }
        throw new RuntimeException("Número " + numero + " no existe en la ruleta");
    }

    //Ahora el metodo de la accion de la ruleta
    public HashMap<String, Object> girarRuleta() {

        Random random = new Random();
        int elNumeroGanador = random.nextInt(37); // 0 - 36
        String colorSelecionado = encontrarColor(elNumeroGanador);

        HashMap<String, Object> premio = new HashMap<>();
        premio.put("color", colorSelecionado);
        premio.put("numero", elNumeroGanador);

        return premio;
    }
    
    //Este es un getter de prueba
    public HashMap<String, ArrayList<Integer>> getDistribucionColores() {
        return posicionNumerosRuleta;
    }
}
