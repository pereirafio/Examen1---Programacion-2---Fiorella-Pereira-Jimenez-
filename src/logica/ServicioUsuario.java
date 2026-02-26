/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package logica;
/**
 *
 * @author laboratorio
 */
import accesoDatos.UsuarioDAOArchivo;
import entidades.Usuario;
import java.io.IOException;
import java.util.List; 

public class ServicioUsuario {

    private final UsuarioDAOArchivo dao;

    public ServicioUsuario(String nombreArchivo) {
        this.dao = new UsuarioDAOArchivo(nombreArchivo);
    }

    public void registrarUsuario(String nombre, String correo)
            throws IOException {

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                    "El nombre no puede estar vacío.");
        }

        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException(
                    "El correo electrónico es inválido.");
        }

        Usuario usuario = new Usuario(nombre, correo);
        dao.guardarUsuario(usuario);
    }

    public List<Usuario> obtenerUsuarios() throws IOException {
        return dao.listarUsuarios();
    }
}
