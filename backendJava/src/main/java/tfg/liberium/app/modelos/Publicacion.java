package tfg.liberium.app.modelos;

import java.sql.Date;

public class Publicacion {

    protected String id;
    protected String titulo;
    protected String descripcion;
    protected Date fecha;
    protected Usuario autor;
    protected String pubOriginal_id;
    protected String hilo_id;
    protected String imgPerfil_ruta; // tempt

    public Publicacion(String id, String titulo, String descripcion, Date fecha, Usuario autor, String pubOriginal_id,
            String hilo_id, String imgPerfil_ruta) {
        setId(id);
        setTitulo(titulo);
        setDescripcion(descripcion);
        setFecha(fecha);
        setAutor(autor);
        setPubOriginal_id(pubOriginal_id);
        setHilo_id(hilo_id);
        setImgPerfil_ruta(imgPerfil_ruta);
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Usuario getAutor() {
        return autor;
    }

    public void setAutor(Usuario autor) {
        this.autor = autor;
    }

    public String getPubOriginal_id() {
        return pubOriginal_id;
    }

    public void setPubOriginal_id(String pubOriginal_id) {
        this.pubOriginal_id = (pubOriginal_id.isBlank() || pubOriginal_id.isEmpty()) ? null : pubOriginal_id;
    }

    public String getHilo_id() {
        return hilo_id;
    }

    public void setHilo_id(String hilo_id) {
        this.hilo_id = hilo_id;
    }

    public String getImgPerfil_ruta() {
        return imgPerfil_ruta;
    }

    public void setImgPerfil_ruta(String imgPerfil_ruta) {
        this.imgPerfil_ruta = imgPerfil_ruta;
    }

}
