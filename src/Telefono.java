/*
Clase 13 - Deber
Ejercicio 2 - Clase Telefono
Autor: Galo Godoy
Enunciado
Crea una clase llamada Telefono que represente un teléfono.
La clase debe tener los siguientes atributos privados:
• marca
• modelo
• precio
*/
public class Telefono {

    private String marca;
    private String modelo;
    private double precio;

    public Telefono(String marca, String modelo, double precio){
        
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }
    public String getMarca(){
        return marca;
    }
    public String getModelo(){
        return modelo;
    }
    public double getPrecio(){
        return precio;
    }
}
