public class Main {
    public static void main(String[] args) {
        Persona p1 = new Persona();
        System.out.println(p1.toString());
        p1.avanzar();
        p1.comer();
        p1.dormir();

        System.out.println("---------------------------------");

        Persona p2 = new Persona("Fer", 29, 'm');
        System.out.println(p2.toString());
        p2.avanzar();
        p2.comer();
        p2.dormir();

        System.out.println("---------------------------------");

        Persona p3 = new Persona("Andres", 24);
        System.out.println(p3.toString());
        p3.avanzar();
        p3.comer();
        p3.dormir();
    }
}


class Persona {
    // atributos
    private int edad;
    private String nombre;
    private char genero;

    // Constructores
    public Persona () {
        this.edad = 0;
        this.nombre = "Sin nombre";
        this.genero = 'X';
        System.out.println("Soy un recien nacido");
    }

    public Persona (String nombre, int edad) {
        this.setNombre(nombre);
        this.setEdad(edad);
        this.genero = 'X';
    }

    public Persona (String nombre, int edad, char genero) {
        this.setNombre(nombre);
        this.setEdad(edad);
        this.setGenero(genero);
    }

    // getters
    public int getEdad() {
        return edad;
    }

    public char getGenero() {
        return genero;
    }

    public String getNombre() {
        return nombre;
    }

    // setters
    public void setEdad(int edad) {
        if ( edad < 0 || edad > 100 ) {
            System.out.println("La edad tiene que ser mayor a 0 y menor que 100");
            this.edad = 0;
        } else {
            this.edad = edad;
        }
    }

    public void setNombre(String nombre) {
        if ( nombre.isEmpty() ) {
            System.out.println("Nombre invalido.");
            this.nombre = "Sin nombre";
        } else {
            this.nombre = nombre;
        }
    }

    public void setGenero(char genero) {
        genero = Character.toUpperCase(genero);
        if ( genero == 'M' || genero == 'F' ) {
            this.genero = genero;
        } else {
            System.out.println("El genero tiene que ser M o F");
            this.genero = 'X';
        }
    }

    // Metodos
    @Override
    public String toString() {
        return "Persona{" +
                "edad=" + edad +
                ", nombre='" + nombre + '\'' +
                ", genero=" + genero +
                '}';
    }

    public void avanzar(){
        if ( this.edad < 2 ) {
            System.out.println("Estoy gateando");
        } else {
            System.out.println("Estoy caminando");
        }
    }

    public void comer(){
        System.out.println("Estoy comiendo");
    }

    public void dormir(){
        System.out.println("Estoy durmiendo");
    }
}