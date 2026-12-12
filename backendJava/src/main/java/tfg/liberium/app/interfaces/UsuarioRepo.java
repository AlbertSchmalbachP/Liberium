package tfg.liberium.app.interfaces;

import tfg.liberium.app.modelos.Usuario;

public interface UsuarioRepo {

    public Usuario crearUsuario(Usuario usuario);
    
    public Usuario cargarUsuario_id(String idUsuario);

    public Usuario actualizarUsuario(String idUsuario, Usuario usuarioActializado);

    public void eliminarUsuario_id(String idUsuario);
}
