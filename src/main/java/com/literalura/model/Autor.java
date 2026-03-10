package com.literalura.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
@Getter
@Setter
@NoArgsConstructor
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(name = "año_nacimiento")
    private Integer añoNacimiento;

    @Column(name = "año_fallecimiento")
    private Integer añoFallecimiento;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Libro> libros = new ArrayList<>();

    public Autor(String nombre, Integer añoNacimiento, Integer añoFallecimiento) {
        this.nombre = nombre;
        this.añoNacimiento = añoNacimiento;
        this.añoFallecimiento = añoFallecimiento;
    }

    @Override
    public String toString() {
        return """
                ── Autor ──────────────────────────────
                Nombre        : %s
                Nacimiento    : %s
                Fallecimiento : %s
                """.formatted(
                nombre,
                añoNacimiento  != null ? añoNacimiento.toString()  : "desconocido",
                añoFallecimiento != null ? añoFallecimiento.toString() : "desconocido"
        );
    }
}