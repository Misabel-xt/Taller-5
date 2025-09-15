package Vehículos ;
// Hacemos la clase pública para que se pueda importar desde otros paquetes.
// Pero la propiedad 'tipo' tendrá acceso de paquete (default).
public class Vehiculo {
    // propiedad con acceso de paquete default
    String tipo;

    // constructor público para poder instanciar desde otros paquetes
    public Vehiculo(String tipo) {
        this.tipo = tipo;
    }

    // método con acceso de paquete
    void mostrarTipo() {
        System.out.println("Tipo: " + tipo);
    }
}


    
