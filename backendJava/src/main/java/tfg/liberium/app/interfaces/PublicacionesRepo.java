package tfg.liberium.app.interfaces;

import java.util.List;

import tfg.liberium.app.modelos.Genero;
import tfg.liberium.app.modelos.Publicacion;

public interface PublicacionesRepo {
    // --------------------- MÉTODOS PUBLICACIONES --------------------- 

    // Las publicaciones tienen padre_id = null
    public List<Publicacion> cargarPublicaciones();

    public List<Publicacion> cargarPublicaciones_generos(List<Genero> generos);

    // crear pub y comentar son metodos distintos para facilitar el flujo y sintaxis del programa.
    //  Aunque sean practicamente identicos, asi no creamos un método separado por un "if" enrome 
    // con dos consultas dentro.
    public void crearPublicacion(Publicacion publicacion);

    // --------------------- MÉTODOS COMENTARIOS --------------------- 

    // Los comentarios tienen padre_id = publicacionOriginal.id
    public List<Publicacion> cargarComentarios(int idPublicacion);

    public void comentar(Publicacion publicacion);

}
