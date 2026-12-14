package tfg.liberium.app.modelos;

import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

public class Oferta {

    protected String id;

    protected String titulo;
    protected String descripcion;

    protected Date fecha;

    protected Usuario id_Usuario;

    protected String tipoOferta;
    protected BigDecimal precio;

    String autorObra;
    String isbn;

    List<Genero> generosObra;
    String[] imagenes;

    public Oferta(String id, String titulo, String descripcion, Date fecha, Usuario id_Usuario, String tipoOferta,
            BigDecimal precio, String autorObra, String isbn, List<Genero> generosObra) {
        setId(id);
        setTitulo(titulo);
        setDescripcion(descripcion);
        setFecha(fecha);
        setId_Usuario(id_Usuario);
        setTipoOferta(tipoOferta);
        setPrecio(precio);
        setAutorObra(autorObra);
        setIsbn(isbn);
        setGenerosObra(generosObra);
        setImagenes(new String[3]);
    }

    public String getId() {return id;}
    public void setId(String id) {this.id = id;}

    public String getTitulo() {return titulo;}
    public void setTitulo(String titulo) {this.titulo = titulo;}

    public String getDescripcion() {return descripcion;}
    public void setDescripcion(String descripcion) {this.descripcion = descripcion;}

    public Date getFecha() {return fecha;}
    public void setFecha(Date fecha) {this.fecha = fecha;}

    public Usuario getId_Usuario() {return id_Usuario;}
    public void setId_Usuario(Usuario id_Usuario) {this.id_Usuario = id_Usuario;}

    public String getTipoOferta() {return tipoOferta;}
    public void setTipoOferta(String tipoOferta) {this.tipoOferta = tipoOferta;}

    public BigDecimal getPrecio() {return precio;}
    public void setPrecio(BigDecimal precio) {this.precio = precio;}

    public String getAutorObra() {return autorObra;}
    public void setAutorObra(String autorObra) {this.autorObra = autorObra;}

    public String getIsbn() {return isbn;}
    public void setIsbn(String isbn) {this.isbn = isbn;}

    public List<Genero> getGenerosObra() {return generosObra;}
    public void setGenerosObra(List<Genero> generosObra) {this.generosObra = generosObra;}

    public String[] getImagenes() {return imagenes;}
    public void setImagenes(String[] imagenes) {this.imagenes = imagenes;}
}
