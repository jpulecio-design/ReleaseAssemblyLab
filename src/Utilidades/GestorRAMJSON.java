package Utilidades;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import modelo.MemoriaRam;

public class GestorRAMJSON {

    private static final String ARCHIVO_RAM = "ram.json";
    private static final Gson gson = new Gson();

    
     // Guarda la lista completa de Memoria RAM en el archivo JSON.
     
    public static void guardarRAM(ArrayList<MemoriaRam> ramList) {
        try (FileWriter writer = new FileWriter(ARCHIVO_RAM)) {
            gson.toJson(ramList, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar RAM en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    
     // Carga la lista completa de Memoria RAM desde el archivo JSON.
     
    public static ArrayList<MemoriaRam> cargarRAM() {
        try (FileReader reader = new FileReader(ARCHIVO_RAM)) {
            Type tipoLista = new TypeToken<ArrayList<MemoriaRam>>() {
            }.getType();
            ArrayList<MemoriaRam> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe, devolvemos una lista vacía
            return new ArrayList<>();
        }
    }

    
     // Devuelve el próximo ID disponible para una nueva Memoria RAM.
     
    public static int obtenerProximoId() {
        ArrayList<MemoriaRam> lista = cargarRAM();
        int maxId = 0;

        for (MemoriaRam r : lista) {
            if (r.getIdComponente() > maxId) {
                maxId = r.getIdComponente();
            }
        }

        return maxId + 1;
    }

    
     // Agrega una nueva Memoria RAM a la lista y guarda los cambios.
     
    public static void agregarRAM(MemoriaRam ram) {
        ArrayList<MemoriaRam> lista = cargarRAM();
        lista.add(ram);
        guardarRAM(lista);
    }
}
