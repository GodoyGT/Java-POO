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



public class Mascota {

    String nombre;
    String especie;
    int edad;

    public Mascota(String nombre, String especie, int edad) {

    this.nombre = nombre;
    this.especie = especie;
    this.edad = edad;
    }

    public void mostrarinfo(){
        
        System.out.println("Nombre: " + nombre);
        System.out.println("Especie: " + especie);
        System.out.println("Edad: " + edad);

        System.out.println("-------------------------");
    }
}