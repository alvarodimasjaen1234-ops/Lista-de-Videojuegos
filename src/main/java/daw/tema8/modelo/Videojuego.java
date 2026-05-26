package daw.tema8.modelo;

// Uso un record porque en clase vimos que para guardar datos
// que no van a cambiar es mejor que una clase normal con getters y setters.
public record Videojuego(String titulo, Plataforma plataforma, Genero genero, int anio, double nota) {

    // Sobreescribo toString para que en el ListView se vea con un buen formato
    // y no salga el "Videojuego[titulo=..., plataforma=...]".
    @Override
    public String toString() {
        return titulo + " - " + plataforma + " (" + nota + ")";
    }
}
