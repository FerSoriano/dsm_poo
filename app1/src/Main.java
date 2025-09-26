public class Main {
    public static void main(String[] args) {
        Saludo saludo = new Saludo();
        saludo.setNombre("Fer");
        saludo.saludar();
    }
}

class Saludo {

    private String nombre;
    private int edad;

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void saludar() {
        if (nombre != null) {
            System.out.println("Hola, " + this.nombre);
        } else {
            System.out.println("Primero asigna un nombre.");
        }
    }
}