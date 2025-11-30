package Utilidades;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.reflect.TypeToken;
import modelo.Usuario;
import modelo.Administrador;
import modelo.Cliente;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GestorUsuarioJSON {

    private static final String ARCHIVO_USUARIOS = "usuarios.json";  //esta constante define el nombre de en donde se guardaran mis usuarios

    private static final Gson gson = new GsonBuilder()
        .registerTypeAdapter(Usuario.class, new InstanceCreator<Usuario>() { //al sewr una clase abstracta se xcrea de esta manera como administrador
            @Override
            public Usuario createInstance(Type type) {
                return new Administrador(); // Instancia por defecto al deserializar
            }
        })
        .create();

    public static void guardarUsuarios(List<Usuario> usuarios) {  
        try (FileWriter writer = new FileWriter(ARCHIVO_USUARIOS)) {//yoma una lista de usuarios y la transforma a un archivo json
            gson.toJson(usuarios, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar usuarios en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static List<Usuario> cargarUsuarios() {
        try (FileReader reader = new FileReader(ARCHIVO_USUARIOS)) {//toma  el archivo json y lo transforma a una lista de usuarios
            Type tipoLista = new TypeToken<ArrayList<Usuario>>(){}.getType();
            List<Usuario> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static void agregarUsuario(Usuario usuario) {    //si el id usuario es menor o igual que 0 genera un id autoincremental, añade nuevo usuario y guarda a la lista
        List<Usuario> usuarios = cargarUsuarios();
        if (usuario.getId_usuario() <= 0) {
            int maxId = 0;
            for (Usuario u : usuarios) {
                if (u.getId_usuario() > maxId) maxId = u.getId_usuario();
            }
            usuario.setId_usuario(maxId + 1);
        }
        usuarios.add(usuario);
        guardarUsuarios(usuarios);
    }

    public static Usuario buscarPorNombre(String nombre) { //busca un usuario correpondiente con su nombre
        for (Usuario u : cargarUsuarios()) {
            if (u.getNombre().equals(nombre)) {   
                return u;
            }
        }
        return null;
    }

    public static Usuario autenticar(String nombre, String contraseña, String tipo) {  //autentica que los tres campos coincidan
        for (Usuario u : cargarUsuarios()) {
            if (u.getNombre().equals(nombre) &&
                u.getContraseña().equals(contraseña) &&
                u.getTipo_usuario().equals(tipo)) {
                return u;
            }
        }
        return null;
    }
}