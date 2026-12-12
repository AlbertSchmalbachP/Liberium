package tfg.liberium.app;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import tfg.liberium.app.modelos.Genero;
import tfg.liberium.app.modelos.Usuario;

@SpringBootApplication
public class AppApplication {

    // Info del usuario de prueba.
    protected static String nombreUsuario = "UsuarioPruba";
    private static String email_Usuario = "EmailPrueba123@gmail.com";
    private static String contrasena_Usuario = "contrasenia123";

    protected static List<Genero> generosVisitados_Usuario;

    protected static String descripcion = "Este es un perfil de prueba.";
    protected static String imgPerfil_ruta_Usuario = "img/foto_perfil.img";
    protected static String imgBanner_ruta_Usuario = "img/banner_perfil.img";

    protected static List<String> ofertasPublicadas_ids_Usuario;
    protected static List<String> publicacionesPublicadas_ids_Usuario;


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

    @Bean
    public CommandLineRunner iniciarUsuarioPrueba() {
        return args -> {
            Usuario usuarioPrueba = new Usuario(contrasena_Usuario, descripcion, email_Usuario,
                    imgBanner_ruta_Usuario, imgPerfil_ruta_Usuario, nombreUsuario);

            System.out.println(usuarioPrueba.getNombreUsuario() + ": " + usuarioPrueba.getEmail());
        };
    }
}
