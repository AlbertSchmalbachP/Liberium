package tfg.liberium.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class AppApplication {

    public static void main(String[] args) {
        SpringApplication.run(AppApplication.class, args);

        System.out.println("Hola. Codigo ejecutado con éxito.");
        System.out.println("Ahora mismo está desactivada la BBDD en el '.yaml' del proyecto java.");
        System.out.println(("CODIGO DE EJECUCIÓN DESDE LA RAÍZ PARA EL PROYECTO: 'mvn clean spring-boot:run -DskipTests' "));
    }

}
