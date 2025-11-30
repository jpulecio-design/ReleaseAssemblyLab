package Utilidades;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.InstanceCreator;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import modelo.Build;
import modelo.Usuario;
import modelo.Administrador;
import modelo.Componente;
import modelo.Procesador;   // Usamos como default

public class GestorBuildJSON {

    private static final String ARCHIVO_BUILDS = "builds.json";

    // Gson con InstanceCreator para Usuario y Componente
    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(Usuario.class, new InstanceCreator<Usuario>() {
                @Override
                public Usuario createInstance(Type type) {
                    return new Administrador(); // Usuario por defecto
                }
            })
            .registerTypeAdapter(Componente.class, new InstanceCreator<Componente>() {
                @Override
                public Componente createInstance(Type type) {
                    return new Procesador(); // Componente por defecto
                }
            })
            .create();

    
     // Guarda la lista completa de builds en el archivo JSON.
     
    public static void guardarBuilds(ArrayList<Build> builds) {
        try (FileWriter writer = new FileWriter(ARCHIVO_BUILDS)) {
            gson.toJson(builds, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar builds en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Carga la lista completa de builds desde el archivo JSON.
     */
    public static ArrayList<Build> cargarBuilds() {
        try (FileReader reader = new FileReader(ARCHIVO_BUILDS)) {
            Type tipoLista = new TypeToken<ArrayList<Build>>() {
            }.getType();
            ArrayList<Build> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe se devuelve una lista vacía
            return new ArrayList<>();
        }
    }

   
     //Devuelve el próximo ID disponible para un nuevo build.
     
    public static int obtenerProximoId() {
        ArrayList<Build> builds = cargarBuilds();
        int maxId = 0;

        for (Build b : builds) {
            if (b.getId() > maxId) {
                maxId = b.getId();
            }
        }

        return maxId + 1;
    }

    
     // Agrega un nuevo build a la lista y guarda los cambios
     
    public static void agregarBuild(Build build) {
        ArrayList<Build> builds = cargarBuilds();
        builds.add(build);
        guardarBuilds(builds);
    }
}
