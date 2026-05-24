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

    // Constructor
    public Telefono(String marca, String modelo, double precio) {

        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
    }

    // Getters
    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public double getPrecio() {
        return precio;
    }

    // Setters
    public void setMarca(String marca) {
        this.marca = marca;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public void setPrecio(double precio) {

        if (precio >= 0) {

            this.precio = precio;

        } else {

            System.out.println("Error: El precio no puede ser negativo");
        }
    }

    // Metodo mostrar informacion
    public void mostrarInfo() {

        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Precio: " + precio);

        System.out.println("----------------------");
    }
}

