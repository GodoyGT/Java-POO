public class App {

    public static void main(String[] args){
        
        Telefono telefono1 = new Telefono("Smsung", "A15", 250.0);
        telefono1.mostrarInfo();

        telefono1.setMarca("Xiaomi");

        telefono1.setModelo("Redmi Note 13");

        telefono1.setPrecio(300.0);

        telefono1.mostrarInfo();

        telefono1.setPrecio(-50);
    }

}
