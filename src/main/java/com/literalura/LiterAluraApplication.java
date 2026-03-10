package com.literalura;

import com.literalura.ui.MenuPrincipal;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

/**
 * Punto de entrada de la aplicación.
 * Implementa CommandLineRunner para que el menú arranque
 * automáticamente después de que Spring inicializa el contexto.
 */
@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

    private final MenuPrincipal menu;

    public LiterAluraApplication(MenuPrincipal menu) {
        this.menu = menu;
    }

    public static void main(String[] args) {
        SpringApplication.run(LiterAluraApplication.class, args);
    }

    @Override
    public void run(String... args) {
        menu.iniciar();
    }
}
