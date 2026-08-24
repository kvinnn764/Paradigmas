// Clase abstracta Animal
abstract class Animal {

    protected String nombre;
    protected int energia;

    // Constructor
    public Animal(String nombre) {
        this.nombre = nombre;
        this.energia = 100;
    }

    // Métodos abstractos
    public abstract void hacerSonido();

    public abstract void moverse();

    // Método normal
    public void mostrarInformacion() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Energía: " + energia);
    }
}


// Clase Perro
class Perro extends Animal {

    private String raza;

    public Perro(String nombre, String raza) {
        super(nombre);
        this.raza = raza;
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Guau guau!");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " corre con sus cuatro patas.");
    }

    public void traerObjeto() {
        System.out.println(nombre + " trae el objeto.");
    }
}


// Clase Gato
class Gato extends Animal {

    private String color;

    public Gato(String nombre, String color) {
        super(nombre);
        this.color = color;
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Miau!");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " camina sigilosamente.");
    }

    public void rasgunar() {
        System.out.println(nombre + " rasguña.");
    }
}


// Clase Pajaro
class Pajaro extends Animal {

    private double envergaduraAlas;

    public Pajaro(String nombre, double envergaduraAlas) {
        super(nombre);
        this.envergaduraAlas = envergaduraAlas;
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Pío pío!");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " vuela por el cielo.");
    }

    public void volar() {
        System.out.println(nombre + " está volando.");
    }
}


// Clase Serpiente
class Serpiente extends Animal {

    private double longitud;

    public Serpiente(String nombre, double longitud) {
        super(nombre);
        this.longitud = longitud;
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: ¡Sssss!");
    }

    @Override
    public void moverse() {
        System.out.println(nombre + " se desliza por el suelo.");
    }

    public void arrastrarse() {
        System.out.println(nombre + " se arrastra.");
    }
}


// Clase principal
public class Main {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println("      SISTEMA DE ANIMALES");
        System.out.println("=================================");
        System.out.println();

        // Array polimórfico
        Animal[] animales = {
            new Perro("Max", "Labrador"),
            new Gato("Michi", "Blanco"),
            new Pajaro("Piolín", 0.25),
            new Serpiente("Kaa", 3.5)
        };

        // Recorrer el array
        for (Animal animal : animales) {

            System.out.println("---------------------------------");

            animal.mostrarInformacion();

            // Ligadura dinámica
            animal.hacerSonido();
            animal.moverse();

            System.out.println();
        }

        System.out.println("---------------------------------");
        System.out.println("Programa terminado correctamente.");
    }
}