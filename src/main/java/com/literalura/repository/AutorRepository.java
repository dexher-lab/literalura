package com.literalura.repository;

import com.literalura.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    Optional<Autor> findByNombre(String nombre);

    @Query("""
            SELECT a FROM Autor a
            WHERE a.añoNacimiento <= :año
            AND (a.añoFallecimiento IS NULL OR a.añoFallecimiento >= :año)
            ORDER BY a.nombre ASC
            """)
    List<Autor> findAutoresVivosEnAño(@Param("año") Integer año);

    // JOIN FETCH carga los libros en la misma consulta — evita LazyInitializationException
    @Query("SELECT a FROM Autor a LEFT JOIN FETCH a.libros ORDER BY a.nombre ASC")
    List<Autor> findAllConLibros();
}