abstract class Material {
    protected String titulo;

    public Material(String titulo) {
        this.titulo = titulo;
    }

    public String getTitulo() {
        return titulo;
    }

    public abstract void mostrarInformacion();
}

class Libro extends Material {
    private String autor;
    private int numeroPaginas;

    public Libro(String titulo, String autor, int numeroPaginas) {
        super(titulo);
        this.autor = autor;
        this.numeroPaginas = numeroPaginas;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Libro: " + titulo + ", Autor: " + autor + ", Paginas: " + numeroPaginas);
    }
}

class Revista extends Material {
    private int numeroEdicion;

    public Revista(String titulo, int numeroEdicion) {
        super(titulo);
        this.numeroEdicion = numeroEdicion;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("Revista: " + titulo + ", Edicion: " + numeroEdicion);
    }
}

public class SistemaBiblioteca {
    public static void main(String[] args) {
        Material[] materiales = {
            new Libro("Cien anios de soledad", "Gabriel Garcia Marquez", 471),
            new Revista("National Geographic", 245)
        };

        System.out.println("=== Sistema de Biblioteca ===");
        for (Material material : materiales) {
            material.mostrarInformacion();
        }
    }
}
