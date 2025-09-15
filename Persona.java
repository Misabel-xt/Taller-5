package persona;
//Clase con acceso de paquete
class Persona {
    
    // atributo nombre privado
    private String nombre;
    // atributo edad com acceso de paquete
    int edad;

    // Constructor de paquete
    Persona(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }

    // getters y setters para el atributo
    //privado nombre.
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método de paquete para mostrar valores de persona
    void mostrarPersona() {
        System.out.println("Nombre: " + nombre + ", Edad: " + edad);
    }
}
    
