package com.literalura.repository;

import com.literalura.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    // Busca por el ID de Gutendex para detectar duplicados antes de guardar
    Optional<Libro> findByGutendexId(Integer gutendexId);

    // Filtra por código de idioma (ej: "en", "es")
    List<Libro> findByIdiomaIgnoreCase(String idioma);

    // Top 10 por número de descargas — usado en opción 6
    @Query("""
            SELECT l FROM Libro l
            ORDER BY l.numeroDescargas DESC
            LIMIT 10
            """)
    List<Libro> findTop10PorDescargas();

    // Todos los idiomas distintos presentes en la BD — usado para mostrar opciones disponibles
    @Query("SELECT DISTINCT l.idioma FROM Libro l ORDER BY l.idioma ASC")
    List<String> findIdiomasDisponibles();
}