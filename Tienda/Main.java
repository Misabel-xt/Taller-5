package Tienda;

public class Main {
    public static void main(String[] args) {
        
        //--EJEECICIO 1--
        Producto p = new Producto("leche", 2600, 15);

        // Acceso directo a las propiedades default
        System.out.println("Nombre: " + p.nombre);
        System.out.println("Precio: " + p.precio);
        System.out.println("Stock: " + p.stock);
        
        // Uso del método con acceso de paquete
        System.out.println("----------------------");
        p.mostrarInfo();
        
        //--EJERCICIO 2--
    }

    }
    
