package tfg.liberium.app;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import tfg.liberium.app.modelos.Genero;

@SpringBootApplication
public class AppApplication {

    public static String[] generos = {
        "Narrativa", "Novela", "Cuento", "Poesía", "Lírica", "Drama", "Teatro", "Épica",
        "Ensayo", "Ciencia ficción", "Fantasía", "Terror", "Novela negra", "Thriller",
        "Suspense", "Romántica", "Histórica", "Aventuras", "Distopía", "Biografía",
        "Memoria", "Autobiografía", "Crónica", "Fábula", "infantil", "juvenil", "Autoayuda"
    };


    public static void main(String[] args) {
        SpringApplication.run(AppApplication.class, args);

        System.out.println("Hola. Codigo ejecutado con éxito.");
        System.out.println("Ahora mismo está desactivada la BBDD en el '.yaml' del proyecto java.");
        System.out.println(("CODIGO DE EJECUCIÓN DESDE LA RAÍZ PARA EL PROYECTO: 'mvn clean spring-boot:run -DskipTests' "));

        for (Genero gen : Genero.getGenerosAnadidos()) {
            System.out.println(gen.getNombre());
        }
    }
    

    // La anotacion @Bean hace que se ejecuten los metodos automaticamente al hacer el metodo
    //  run de la app. @code{SpringApplication.run(AppApplication.class, args);}
    @Bean 
    public CommandLineRunner inicializarGeneros() {
        return args -> {
            for (String genero : generos) {
                try {
                    new Genero(genero);
                } catch (IllegalArgumentException e) {
                    System.err.println(e.getMessage());
                }
            }
        };
    }
}
