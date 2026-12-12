package tfg.liberium.app.modelos;

import java.util.ArrayList;
import java.util.List;

public class Usuario {
    protected String nombreUsuario;
    private String email;
    private String contrasena; // mal. hay que implementar JWT (finales de propyecto)

    protected List<Genero> generosVisitados;

    protected String descripcion;
    protected String imgPerfil_ruta;
    protected String imgBanner_ruta;

    protected List<String> ofertasPublicadas_ids;
    protected List<String> publicacionesPublicadas_ids;

    public Usuario(String contrasena, String descripcion, String email, String imgBanner_ruta, String imgPerfil_ruta, String nombreUsuario, List<String> ofertasPublicadas_ids, List<String> publicacionesPublicadas_ids) {
        setNombreUsuario(nombreUsuario);
        setEmail(email);
        setContrasena(contrasena);

        setGenerosVisitados(new ArrayList<>());
        
        setDescripcion(descripcion);
        setImgPerfil_ruta(imgPerfil_ruta);
        setImgBanner_ruta(imgBanner_ruta);
        setOfertasPublicadas_ids(ofertasPublicadas_ids);
        setPublicacionesPublicadas_ids(publicacionesPublicadas_ids);
    }

    public String getNombreUsuario() {return nombreUsuario;}
    public void setNombreUsuario(String nombreUsuario) {this.nombreUsuario = nombreUsuario;}

    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}

    protected String getContrasena() {return contrasena;}
    private void setContrasena(String contrasena) {this.contrasena = contrasena;}

    public List<Genero> getGenerosVisitados() {return generosVisitados;}
    public void setGenerosVisitados(List<Genero> generosVisitados) {this.generosVisitados = generosVisitados;}

    public String getDescripcion() {return descripcion;}
    public void setDescripcion(String descripcion) {this.descripcion = descripcion;}

    public String getImgPerfil_ruta() {return imgPerfil_ruta;}
    public void setImgPerfil_ruta(String imgPerfil_ruta) {this.imgPerfil_ruta = imgPerfil_ruta;}

    public String getImgBanner_ruta() {return imgBanner_ruta;}
    public void setImgBanner_ruta(String imgBanner_ruta) {this.imgBanner_ruta = imgBanner_ruta;}

    public List<String> getOfertasPublicadas_ids() {return ofertasPublicadas_ids;}
    public void setOfertasPublicadas_ids(List<String> ofertasPublicadas_ids) {this.ofertasPublicadas_ids = ofertasPublicadas_ids;}

    public List<String> getPublicacionesPublicadas_ids() {return publicacionesPublicadas_ids;}
    public void setPublicacionesPublicadas_ids(List<String> publicacionesPublicadas_ids) {this.publicacionesPublicadas_ids = publicacionesPublicadas_ids;}


}
