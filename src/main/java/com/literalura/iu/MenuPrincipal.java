package com.literalura.ui;

import com.literalura.model.Autor;
import com.literalura.model.Libro;
import com.literalura.service.AutorService;
import com.literalura.service.LibroService;
import org.springframework.stereotype.Component;
import java.util.IntSummaryStatistics;
import java.util.List;
import java.util.Scanner;

/**
 * Clase responsable exclusivamente de la interacción con el usuario por consola.
 * No contiene lógica de negocio — delega todo a los servicios.
 */
@Component
public class MenuPrincipal {

    private final LibroService libroService;
    private final AutorService autorService;
    private final Scanner scanner = new Scanner(System.in);

    public MenuPrincipal(LibroService libroService, AutorService autorService) {
        this.libroService = libroService;
        this.autorService = autorService;
    }

    public void iniciar() {
        int opcion = -1;

        while (opcion != 0) {
            mostrarMenu();
            opcion = leerEnteroValido("Ingresa una opción: ", 0, 7);

            switch (opcion) {
                case 1 -> buscarLibro();
                case 2 -> listarLibros();
                case 3 -> listarAutores();
                case 4 -> autoresVivosEnAño();
                case 5 -> librosPorIdioma();
                case 6 -> top10Descargas();
                case 7 -> estadisticasDescargas();
                case 0 -> System.out.println("\n👋 ¡Hasta luego!\n");
            }
        }
    }

    // ─── Opciones del menú ────────────────────────────────────────────────────

    private void buscarLibro() {
        System.out.print("\nIngresa el título del libro a buscar: ");
        String titulo = scanner.nextLine().trim();
        if (titulo.isBlank()) {
            System.out.println("⚠️  El título no puede estar vacío.");
            return;
        }
        System.out.println("\n🔍 Buscando en Gutendex...");
        String resultado = libroService.buscarYGuardar(titulo);
        System.out.println(resultado);
    }

    private void listarLibros() {
        List<Libro> libros = libroService.listarTodos();
        if (libros.isEmpty()) {
            System.out.println("\n📭 No hay libros registrados aún.");
            return;
        }
        System.out.println("\n📚 Libros registrados (" + libros.size() + "):\n");
        // stream + forEach con lambda
        libros.forEach(System.out::println);
    }

    private void listarAutores() {
        List<Autor> autores = autorService.listarTodos();
        if (autores.isEmpty()) {
            System.out.println("\n📭 No hay autores registrados aún.");
            return;
        }
        System.out.println("\n🖊️  Autores registrados (" + autores.size() + "):\n");
        autores.forEach(a -> {
            System.out.println(a);
            // stream + map + joining para listar los libros del autor en una línea
            String titulos = a.getLibros()
                    .stream()
                    .map(Libro::getTitulo)
                    .reduce((t1, t2) -> t1 + " / " + t2)
                    .orElse("sin libros registrados");
            System.out.println("  Libros : " + titulos + "\n");
        });
    }

    private void autoresVivosEnAño() {
        int año = leerEnteroValido("Ingresa el año a consultar (ej: 1850): ", 1400, 2025);
        List<Autor> autores = autorService.listarVivosEnAño(año);
        if (autores.isEmpty()) {
            System.out.println("\n📭 No se encontraron autores vivos en el año " + año + ".");
            return;
        }
        System.out.println("\n🕰️  Autores vivos en " + año + " (" + autores.size() + "):\n");
        autores.forEach(System.out::println);
    }

    private void librosPorIdioma() {
        List<String> idiomas = libroService.listarIdiomasDisponibles();
        if (idiomas.isEmpty()) {
            System.out.println("\n📭 No hay libros registrados aún. Busca un libro primero.");
            return;
        }
        System.out.println("\n🌐 Idiomas disponibles en la base de datos:");
        // stream + forEach para mostrar idiomas numerados
        idiomas.forEach(i -> System.out.println("   • " + i));

        System.out.print("\nIngresa el código de idioma (ej: en, es, fr): ");
        String idioma = scanner.nextLine().trim().toLowerCase();

        List<Libro> libros = libroService.listarPorIdioma(idioma);
        if (libros.isEmpty()) {
            System.out.println("📭 No se encontraron libros en idioma \"" + idioma + "\".");
            return;
        }
        System.out.println("\n📚 Libros en idioma \"" + idioma + "\" (" + libros.size() + "):\n");
        libros.forEach(System.out::println);
    }

    private void top10Descargas() {
        List<Libro> top = libroService.top10PorDescargas();
        if (top.isEmpty()) {
            System.out.println("\n📭 No hay libros registrados aún.");
            return;
        }
        System.out.println("\n🏆 Top 10 libros más descargados:\n");
        // stream + índice para numerar el ranking
        var contador = new int[]{1};
        top.stream()
                .forEach(l -> {
                    System.out.printf("  %2d. %-50s %,10d descargas%n",
                            contador[0]++, l.getTitulo(), l.getNumeroDescargas());
                });
        System.out.println();
    }

    private void estadisticasDescargas() {
        IntSummaryStatistics stats = libroService.estadisticasDescargas();
        if (stats.getCount() == 0) {
            System.out.println("\n📭 No hay libros registrados aún.");
            return;
        }
        System.out.printf("""

                📊 Estadísticas de descargas
                ─────────────────────────────────────
                  Libros analizados : %d
                  Total descargas   : %,d
                  Promedio          : %,.0f
                  Máximo            : %,d
                  Mínimo            : %,d
                ─────────────────────────────────────
                %n""",
                stats.getCount(),
                (long) stats.getSum(),
                stats.getAverage(),
                stats.getMax(),
                stats.getMin());
    }

    // ─── Utilidades de consola ────────────────────────────────────────────────

    private void mostrarMenu() {
        System.out.println("""
                
                ╔══════════════════════════════════════╗
                ║          📖  LiterAlura               ║
                ╠══════════════════════════════════════╣
                ║  1 - Buscar libro por título          ║
                ║  2 - Listar libros registrados        ║
                ║  3 - Listar autores registrados       ║
                ║  4 - Autores vivos en un año          ║
                ║  5 - Libros por idioma                ║
                ║  6 - Top 10 más descargados           ║
                ║  7 - Estadísticas de descargas        ║
                ║  0 - Salir                            ║
                ╚══════════════════════════════════════╝
                """);
    }

    /**
     * Solicita un entero al usuario en un rango válido.
     * Repite la pregunta si el usuario ingresa texto o un número fuera del rango.
     * Demuestra validación robusta de entrada — nunca lanza NumberFormatException al usuario.
     */
    private int leerEnteroValido(String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String linea = scanner.nextLine().trim();
            try {
                int valor = Integer.parseInt(linea);
                if (valor >= min && valor <= max) return valor;
                System.out.printf("⚠️  Ingresa un número entre %d y %d.%n", min, max);
            } catch (NumberFormatException e) {
                System.out.println("⚠️  Ingresa únicamente un número.");
            }
        }
    }
}