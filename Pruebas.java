package Pruebas;
import Vehiculos.Vehiculo;
import Vehiculos.Moto;
public class Pruebas {
    public static void main(String[] args) {
        /*No se puede acceder al atributo "tipo", 
         * ya que tiene tipo de acceso default.
         * Solo se podra acceder a el dentro del mismo paquete
         */
        
        Vehiculo v = new Vehiculo("Terrestre");
        System.out.println("Vehiculo de tipo: " + v.tipo);

        Moto m = new Moto("Deportiva");
        System.out.println("Moto de tipo: " + m.tipo);
    }
}
    
