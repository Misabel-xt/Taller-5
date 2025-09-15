package Vehículos ;

// Clase hija en el mismo paquete vehiculos
public class Moto extends Vehiculo {
    //Llamamos al constructor de la clase padre
    public Moto(String tipo) {
        super(tipo);
    }
    
    public void arrancar() {
        // Esto compila porque Moto está en el mismo paquete que Vehiculo
        System.out.println("La moto de tipo " + tipo + " ha arrancado.");
    }
}