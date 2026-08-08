abstract class Animal {
    protected String nombre;

    public Animal(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public abstract void hacerSonido();
}

class Perro extends Animal {
    public Perro(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau guau");
    }
}

class Gato extends Animal {
    public Gato(String nombre) {
        super(nombre);
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Miau");
    }
}

public class SistemaAnimales {
    public static void main(String[] args) {
        Animal[] animales = {
            new Perro("Firulais"),
            new Gato("Michi"),
            new Perro("Rocky"),
            new Gato("Luna")
        };

        System.out.println("=== Sistema de Animales ===");
        for (Animal animal : animales) {
            animal.hacerSonido();
        }
    }
}
