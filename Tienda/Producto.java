package Tienda;
/*Ejercicio 1: Clase Producto
Crea una clase Producto con las propiedades nombre, precio y stock. Define:
1. Todas las propiedades deben tener acceso de paquete (default).
2. Crea un constructor con acceso de paquete que inicialice todas las propiedades.
3. Crea un método mostrarInfo() con acceso de paquete para mostrar los detalles del producto.
4. Crea una clase de prueba dentro del mismo paquete y verifica que se pueden acceder correctamente a los miembros.*/

    class Producto {
    // Propiedades con acceso default (de paquete)
    String nombre;
    int precio;
    int stock;

    // Constructor con acceso default
        Producto(String nombre, int precio, int stock) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    // Método con acceso default para mostrar la informacion
    void mostrarInfo() {
        System.out.println("Producto: " + nombre +
                           "\nPrecio: " + precio +
                           "\nStock: " + stock);
        }
     }
    
