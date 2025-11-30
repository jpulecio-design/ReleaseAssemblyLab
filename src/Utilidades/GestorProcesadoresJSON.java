package Utilidades;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import modelo.Procesador;



 
public class GestorProcesadoresJSON {

    private static final String ARCHIVO_PROCESADORES = "procesadores.json";
    private static final Gson gson = new Gson();

    public static void guardarProcesadores(ArrayList<Procesador> procesadores) {
        try (FileWriter writer = new FileWriter(ARCHIVO_PROCESADORES)) {
            gson.toJson(procesadores, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar procesadores en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static ArrayList<Procesador> cargarProcesadores() {
        try (FileReader reader = new FileReader(ARCHIVO_PROCESADORES)) {
            Type tipoLista = new TypeToken<ArrayList<Procesador>>() {
            }.getType();
            ArrayList<Procesador> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe no se  trata como error
            return new ArrayList<>();
        }
    }

    public static int obtenerProximoId() {
        ArrayList<Procesador> procesadores = cargarProcesadores();
        int maxId = 0;

        for (Procesador p : procesadores) {
            if (p.getIdComponente() > maxId) {
                maxId = p.getIdComponente();
            }
        }

        return maxId + 1;
    }

    public static void agregarProcesador(Procesador procesador) {
        ArrayList<Procesador> procesadores = cargarProcesadores();
        procesadores.add(procesador);
        guardarProcesadores(procesadores);
    }
}
