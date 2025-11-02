package ruletafrancesa;

import java.util.HashMap;

//**La clase Apuesta es una clase abstracta*/
public abstract class Apuesta {
 protected int apuestaBase; //Valor base y para que las clases hijas accedan.
 
 //Vontructor incializado con un valor base de 10
 public Apuesta(){
     this.apuestaBase = 10; // Indico el valor inicial
 }
 
 //Esto son los metodos 
 public abstract boolean ejecutar(Banca banca, Jugador jugador, HashMap<String, Object> resultado);
 public abstract String getTipo();
 public abstract int getApuestaActual();
 
}