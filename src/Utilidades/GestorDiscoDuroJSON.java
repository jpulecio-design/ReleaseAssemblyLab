package Utilidades;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import modelo.DiscoDuro;

public class GestorDiscoDuroJSON {

    private static final String ARCHIVO_DISCOSDUROS = "discosduros.json";
    private static final Gson gson = new Gson();

    public static void guardarDiscosDuros(ArrayList<DiscoDuro> discosduros) {
        try (FileWriter writer = new FileWriter(ARCHIVO_DISCOSDUROS)) {
            gson.toJson(discosduros, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar los discos duros en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static ArrayList<DiscoDuro> cargarDiscosDuros() {
        try (FileReader reader = new FileReader(ARCHIVO_DISCOSDUROS)) {
            Type tipoLista = new TypeToken<ArrayList<DiscoDuro>>() {
            }.getType();
            ArrayList<DiscoDuro> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe no se trata como error
            return new ArrayList<>();
        }
    }

    public static int obtenerProximoId() {
        ArrayList<DiscoDuro> discosduros = cargarDiscosDuros();
        int maxId = 0;

        for (DiscoDuro d : discosduros) {
            if (d.getIdComponente() > maxId) {
                maxId = d.getIdComponente();
            }
        }

        return maxId + 1;
    }

    public static void agregarDiscoDuro(DiscoDuro discoduro) {
        ArrayList<DiscoDuro> discosduros = cargarDiscosDuros();
        discosduros.add(discoduro);
        guardarDiscosDuros(discosduros);
    }
}
