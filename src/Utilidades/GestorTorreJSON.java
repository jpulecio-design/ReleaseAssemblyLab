/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Utilidades;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import modelo.Torre;

public class GestorTorreJSON {

    private static final String ARCHIVO_TORRES = "torres.json";
    private static final Gson gson = new Gson();

    // Guarda la lista completa de torres en el archivo JSON.
    public static void guardarTorres(ArrayList<Torre> torres) {
        try (FileWriter writer = new FileWriter(ARCHIVO_TORRES)) {
            gson.toJson(torres, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar torres en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    
     // Carga la lista completa de torres desde el archivo JSON.
     
    public static ArrayList<Torre> cargarTorres() {
        try (FileReader reader = new FileReader(ARCHIVO_TORRES)) {
            Type tipoLista = new TypeToken<ArrayList<Torre>>() {
            }.getType();
            ArrayList<Torre> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe, devolvemos una lista vacía
            return new ArrayList<>();
        }
    }

    
     // Devuelve el próximo ID disponible para una nueva torre.
     
    public static int obtenerProximoId() {
        ArrayList<Torre> torres = cargarTorres();
        int maxId = 0;

        for (Torre t : torres) {
            if (t.getIdComponente() > maxId) {
                maxId = t.getIdComponente();
            }
        }

        return maxId + 1;
    }

   
     // Agrega una nueva torre a la lista y guarda los cambios.
     
    public static void agregarTorre(Torre torre) {
        ArrayList<Torre> torres = cargarTorres();
        torres.add(torre);
        guardarTorres(torres);
    }
}
