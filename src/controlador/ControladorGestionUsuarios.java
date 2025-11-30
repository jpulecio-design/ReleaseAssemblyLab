package controlador;

import Utilidades.GestorUsuarioJSON;
import modelo.Usuario;
import javax.swing.JOptionPane;
import java.util.List;

public class ControladorGestionUsuarios {

    public static String listarTodos() {  //mostrar la lista completa de usuarios
        List<Usuario> usuarios = GestorUsuarioJSON.cargarUsuarios();
        if (usuarios.isEmpty()) {  //si no hay usuarios devuelve un mensaje
            return "No hay usuarios registrados.";
        }

        StringBuilder sb = new StringBuilder("Usuarios registrados:\n\n");  //se hay construye un stringbuilder con los datos de cada usuario
        for (Usuario u : usuarios) {
            sb.append("ID: ").append(u.getId_usuario())
              .append(" | Nombre: ").append(u.getNombre())
              .append(" | Tipo: ").append(u.getTipo_usuario())
              .append("\n");
        }
        return sb.toString();
    }

    public static String verUltimo() {    //muestra unicamente el ultimo usuario creado
        List<Usuario> usuarios = GestorUsuarioJSON.cargarUsuarios();   //obtiene la lista completa
        if (usuarios.isEmpty()) {
            return "No hay usuarios registrados.";
        }
        Usuario ultimo = usuarios.get(usuarios.size() - 1);     //toma el ultimo elemento
        return String.format(                   //devuelve sus datos formateados
            "Último usuario creado:\nID: %d\nNombre: %s\nTipo: %s",
            ultimo.getId_usuario(),
            ultimo.getNombre(),
            ultimo.getTipo_usuario()
        );
    }

    public static String buscar(String input) {   //buscar por nombre o id
        if (input == null || input.trim().isEmpty()) {   //si esta vacio sale mensaje de que se debe ingresar algo
            return "Ingresa un nombre o ID.";
        }

        List<Usuario> usuarios = GestorUsuarioJSON.cargarUsuarios();
        Usuario encontrado = null;

        try {    //si funciona busca por id
            int id = Integer.parseInt(input.trim());
            for (Usuario u : usuarios) {
                if (u.getId_usuario() == id) {
                    encontrado = u;
                    break;
                }
            }
        } catch (NumberFormatException e) {//si funciona busca por id o por nombre
            for (Usuario u : usuarios) {
                if (u.getNombre().equalsIgnoreCase(input.trim())) {
                    encontrado = u;
                    break;
                }
            }
        }

        if (encontrado != null) {
            return String.format(
                "Usuario encontrado:\nID: %d\nNombre: %s\nTipo: %s",
                encontrado.getId_usuario(),
                encontrado.getNombre(),
                encontrado.getTipo_usuario()
            );
        } else {
            return "Usuario no encontrado.";
        }
    }

    public static String modificar(int id, String nuevoNombre, String nuevaContraseña, String nuevoTipo) {  //modifica los datos de un usuario por su id
        List<Usuario> usuarios = GestorUsuarioJSON.cargarUsuarios();
        boolean encontrado = false;    //booleano para el ciclo de busqueda para modificar

        for (Usuario u : usuarios) {   //recorre la lista buscando al usuario a modificar
            if (u.getId_usuario() == id) {
                u.setNombre(nuevoNombre.trim());
                u.setContraseña(nuevaContraseña.trim());
                u.setTipo_usuario(nuevoTipo);
                GestorUsuarioJSON.guardarUsuarios(usuarios);    //guarda al usuario de vuelta en la lista
                encontrado = true;
                break;
            }
        }

        return encontrado ? "Usuario modificado exitosamente." : "No se encontro el usuario.";
    }

    public static String eliminar(int id) {   //elimina usuarios por medio de su id
        List<Usuario> usuarios = GestorUsuarioJSON.cargarUsuarios();
        boolean eliminado = usuarios.removeIf(u -> u.getId_usuario() == id);   //removeif en caso de q su id coincida

        if (eliminado) {
            GestorUsuarioJSON.guardarUsuarios(usuarios);   //si se elimino uno guarda la lista actualizada
            return "Usuario eliminado correctamente.";
        } else {
            return "No se encontro un usuario con ese ID.";
        }
    }

    public static void mostrarError(String mensaje) {  //son metodos usando joption para mostrar de buena forma el exito o error de una accion
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }

    public static void mostrarExito(String mensaje) {
        JOptionPane.showMessageDialog(null, mensaje, "Éxito", JOptionPane.INFORMATION_MESSAGE);
    }
}