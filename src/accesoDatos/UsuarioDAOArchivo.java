/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package accesoDatos;
/**
 *
 * @author laboratorio
 */
import entidades.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAOArchivo {

    private File archivo;

    public UsuarioDAOArchivo(String nombreArchivo) {
        this.archivo = new File(nombreArchivo);
    }

    public void guardarUsuario(Usuario usuario) throws IOException {

        try (BufferedWriter bw =
                     new BufferedWriter(new FileWriter(archivo, true))) {

            bw.write(usuario.getNombre() + "," + usuario.getCorreo());
            bw.newLine();
        }
    }

    public List<Usuario> listarUsuarios() throws IOException {

        List<Usuario> lista = new ArrayList<>();

        if (!archivo.exists()) {
            return lista;
        }

        try (BufferedReader br =
                     new BufferedReader(new FileReader(archivo))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length == 2) {
                    Usuario usuario =
                            new Usuario(datos[0], datos[1]);
                    lista.add(usuario);
                }
            }
        }

        return lista;
    }
}