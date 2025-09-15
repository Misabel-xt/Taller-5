//Package persona
public class pruebaPersona {
    
    public static void main(String[] args) {
        Persona p = new Persona("María", 30);

        // Acceso directo a 'edad' porque es de tipo default
        System.out.println("Edad (acceso directo): " + p.edad);

        //Solo se puede acceder a nombre por medio 
        //de un getter, ya que es un atributo de tipo privado
        System.out.println("Nombre: " + p.getNombre());

        //Imprimir datos de persona
        p.mostrarPersona();
    }
}
