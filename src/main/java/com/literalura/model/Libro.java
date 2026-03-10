package com.literalura.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "libros")
@Getter
@Setter
@NoArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "gutendex_id", nullable = false, unique = true)
    private Integer gutendexId;

    @Column(nullable = false)
    private String titulo;

    @Column(nullable = false, length = 10)
    private String idioma;

    @Column(name = "numero_descargas")
    private Integer numeroDescargas;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "autor_id")
    private Autor autor;

    public Libro(Integer gutendexId, String titulo, String idioma,
                 Integer numeroDescargas, Autor autor) {
        this.gutendexId      = gutendexId;
        this.titulo          = titulo;
        this.idioma          = idioma;
        this.numeroDescargas = numeroDescargas;
        this.autor           = autor;
    }

    @Override
    public String toString() {
        String nombreAutor = (autor != null) ? autor.getNombre() : "desconocido";
        return """
                ┌─────────────────────────────────────
                │ Título     : %s
                │ Autor      : %s
                │ Idioma     : %s
                │ Descargas  : %,d
                └─────────────────────────────────────
                """.formatted(titulo, nombreAutor, idioma,
                numeroDescargas != null ? numeroDescargas : 0);
    }
}