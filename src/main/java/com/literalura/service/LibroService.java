package com.literalura.service;

import com.literalura.client.GutendexClient;
import com.literalura.dto.AutorApiDto;
import com.literalura.dto.LibroApiDto;
import com.literalura.dto.RespuestaApiDto;
import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.repository.AutorRepository;
import com.literalura.repository.LibroRepository;
import org.springframework.stereotype.Service;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Optional;

@Service
public class LibroService {

    private final LibroRepository libroRepository;
    private final AutorRepository autorRepository;
    private final GutendexClient gutendexClient;

    public LibroService(LibroRepository libroRepository,
                        AutorRepository autorRepository,
                        GutendexClient gutendexClient) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
        this.gutendexClient  = gutendexClient;
    }

    /**
     * Busca un libro por título en Gutendex y lo persiste si no existe ya en la BD.
     * @return mensaje descriptivo del resultado de la operación
     */
    public String buscarYGuardar(String titulo) {
        RespuestaApiDto respuesta = gutendexClient.buscarPorTitulo(titulo);

        if (respuesta == null || respuesta.results().isEmpty()) {
            return "❌ No se encontró ningún libro con ese título en Gutendex.";
        }

        // Tomamos el primer resultado — stream + findFirst
        LibroApiDto libroApi = respuesta.results()
                .stream()
                .findFirst()
                .orElseThrow();

        // ¿Ya existe en la BD local?
        Optional<Libro> existente = libroRepository.findByGutendexId(libroApi.id());
        if (existente.isPresent()) {
            return "⚠️  El libro \"" + existente.get().getTitulo()
                    + "\" ya se encuentra registrado en la base de datos.";
        }

        // Obtener o crear el autor
        Autor autor = resolverAutor(libroApi);

        // Obtener el primer idioma disponible — stream + findFirst
        String idioma = libroApi.languages()
                .stream()
                .findFirst()
                .orElse("desconocido");

        Libro libro = new Libro(
                libroApi.id(),
                libroApi.title(),
                idioma,
                libroApi.downloadCount(),
                autor
        );

        libroRepository.save(libro);
        return "✅ Libro guardado:\n" + libro;
    }

    /**
     * Busca el autor en la BD por nombre; si no existe, lo crea.
     * Evita duplicar autores con el mismo nombre.
     */
    private Autor resolverAutor(LibroApiDto libroApi) {
        // stream + findFirst sobre la lista de autores del libro
        AutorApiDto autorApi = libroApi.authors()
                .stream()
                .findFirst()
                .orElse(null);

        if (autorApi == null) {
            return null;
        }

        return autorRepository.findByNombre(autorApi.name())
                .orElseGet(() -> {
                    Autor nuevo = new Autor(autorApi.name(),
                            autorApi.birthYear(),
                            autorApi.deathYear());
                    return autorRepository.save(nuevo);
                });
    }

    /** Retorna todos los libros ordenados por título — stream + sorted */
    public List<Libro> listarTodos() {
        return libroRepository.findAll()
                .stream()
                .sorted((a, b) -> a.getTitulo().compareToIgnoreCase(b.getTitulo()))
                .toList();
    }

    /** Retorna libros filtrados por idioma */
    public List<Libro> listarPorIdioma(String idioma) {
        return libroRepository.findByIdiomaIgnoreCase(idioma);
    }

    /** Retorna los idiomas distintos que hay en la BD */
    public List<String> listarIdiomasDisponibles() {
        return libroRepository.findIdiomasDisponibles();
    }

    /** Top 10 libros más descargados */
    public List<Libro> top10PorDescargas() {
        return libroRepository.findTop10PorDescargas();
    }

    /**
     * Estadísticas de descargas usando IntSummaryStatistics.
     * Demuestra uso de stream + mapToInt + summaryStatistics.
     */
    public IntSummaryStatistics estadisticasDescargas() {
        return libroRepository.findAll()
                .stream()
                .mapToInt(l -> l.getNumeroDescargas() != null ? l.getNumeroDescargas() : 0)
                .summaryStatistics();
    }
}