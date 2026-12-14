package tfg.liberium.app.interfaces;

import java.util.List;

import tfg.liberium.app.modelos.Oferta;

public interface OfertasRepo {

    public List<Oferta> listarOfertas();
    
    public Oferta cargarOferta_id(String idOferta);

    public Oferta crearOferta(Oferta oferta);

    public void actualizarDatosOferta(String idOferta, Oferta ofertaActualizada);

    public void eliminarOferta_id(String idOferta);

}
