package tfg.liberium.app.repositorios;

import java.util.List;

import tfg.liberium.app.interfaces.PublicacionesRepo;
import tfg.liberium.app.modelos.Genero;
import tfg.liberium.app.modelos.Publicacion;

public class PublicacionSQL implements PublicacionesRepo {

    @Override
    public List<Publicacion> cargarPublicaciones() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cargarPublicaciones'");
    }

    @Override
    public List<Publicacion> cargarPublicaciones_generos(List<Genero> generos) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cargarPublicaciones_generos'");
    }

    @Override
    public void crearPublicacion(Publicacion publicacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'crearPublicacion'");
    }

    @Override
    public List<Publicacion> cargarComentarios(int idPublicacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'cargarComentarios'");
    }

    @Override
    public void comentar(Publicacion publicacion) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'comentar'");
    }

}
