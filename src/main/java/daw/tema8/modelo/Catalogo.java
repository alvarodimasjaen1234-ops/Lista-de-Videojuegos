package daw.tema8.modelo;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

// Clase que se encarga de guardar y manejar todos los videojuegos.
// Aquí es donde meto los métodos con programación funcional (streams, lambdas...)
public class Catalogo {

    private final List<Videojuego> juegos;

    public Catalogo() {
        this.juegos = new ArrayList<>();
    }

    //Métodos para añadir y quitar

    public void anadir(Videojuego v) {
        juegos.add(v);
    }

    public void eliminar(Videojuego v) {
        juegos.remove(v);
    }

    // Devuelvo una copia.
    public List<Videojuego> obtenerTodos() {
        return new ArrayList<>(juegos);
    }

    public int getTamano() {
        return juegos.size();
    }


    // Filtra los juegos por género usando un stream y un filter con lambda.
    public List<Videojuego> filtrarPorGenero(Genero g) {
        return juegos.stream()
                .filter(j -> j.genero() == g)
                .collect(Collectors.toList());
    }

    // Lo mismo pero para plataforma
    public List<Videojuego> filtrarPorPlataforma(Plataforma p) {
        return juegos.stream()
                .filter(j -> j.plataforma() == p)
                .collect(Collectors.toList());
    }

    // Calcula la nota media de todos los juegos del catálogo.
    // Si no hay juegos devuelve 0
    public double notaMedia() {
        return juegos.stream()
                .mapToDouble(Videojuego::nota)
                .average()
                .orElse(0.0);
    }

    // Devuelve los juegos ordenados de mayor a menor nota.
    public List<Videojuego> ordenarPorNota() {
        return juegos.stream()
                .sorted(Comparator.comparingDouble(Videojuego::nota).reversed())
                .collect(Collectors.toList());
    }

    // Cuenta cuántos juegos hay de un género concreto.
    public long contarPorGenero(Genero g) {
        return juegos.stream()
                .filter(j -> j.genero() == g)
                .count();
    }

    // Devuelve el juego con la nota más alta. Si no hay ninguno devuelve null.
    public Videojuego mejorJuego() {
        return juegos.stream()
                .max(Comparator.comparingDouble(Videojuego::nota))
                .orElse(null);
    }

    // Comprueba si ya existe un juego con ese título.
    // Lo uso para que no se pueda añadir dos veces el mismo juego.
    public boolean existeTitulo(String titulo) {
        return juegos.stream()
                .anyMatch(j -> j.titulo().equalsIgnoreCase(titulo));
    }
}
