package tfg.liberium.app.modelos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Genero {

    protected static List<Genero> generosAnadidos = new ArrayList<>(Arrays.asList());

    protected String nombre;

    public Genero(String nombre) {
        setNombre(nombre);

        if (this.nombre == null) {
            throw new IllegalArgumentException("nombre de género vacio.");
        }
        generosAnadidos.add(this);
    }

    public boolean validarGenero(String nombre) {
        for (Genero gen : generosAnadidos) {
            if (gen.nombre.equals(nombre)) {
                return false;
            }
        }
        return true;
    }

    public static List<Genero> getGenerosAnadidos() {return generosAnadidos;}
    public static void setGenerosAnadidos(List<Genero> generosAnadidos) {Genero.generosAnadidos = generosAnadidos;}

    public String getNombre() {return nombre;}
    public void setNombre(String nombre) {this.nombre = validarGenero(nombre) ? nombre : null;    }

}
