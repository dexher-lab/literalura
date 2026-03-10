package com.literalura.service;

import com.literalura.model.Autor;
import com.literalura.repository.AutorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AutorService {

    private final AutorRepository autorRepository;

    public AutorService(AutorRepository autorRepository) {
        this.autorRepository = autorRepository;
    }

    /**
     * Retorna todos los autores con sus libros cargados en una sola consulta
     * mediante JOIN FETCH — evita LazyInitializationException al acceder
     * a la colección de libros fuera de la sesión JPA.
     */
    public List<Autor> listarTodos() {
        return autorRepository.findAllConLibros();
    }

    public List<Autor> listarVivosEnAño(Integer año) {
        return autorRepository.findAutoresVivosEnAño(año);
    }
}