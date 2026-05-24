/*
Clase 13 - Deber
Ejercicio 1 - Clase Mascota
Autor: Galo Godoy
Enunciado
Crea una clase llamada Mascota que represente una mascota sencilla.
La clase debe tener los siguientes atributos:
• nombre
• especie
• edad
*/

public class App {
    public static void main (String [] args){

        Mascota mascota1= new Mascota ("Firulais", "Perro", 3);
        Mascota mascota2= new Mascota ("Michi", "Gato", 2);

        mascota1.mostrarinfo();
        mascota2.mostrarinfo();
    }
}