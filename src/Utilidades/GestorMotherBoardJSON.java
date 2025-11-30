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
import modelo.MotherBoard;

public class GestorMotherBoardJSON {
    private static final String ARCHIVO_MOTHERBOARD = "motherboard.json";
    private static final Gson gson = new Gson();

    /**
     * Guarda la lista completa de motherboards en el archivo JSON.
     */
    public static void guardarMotherBoards(ArrayList<MotherBoard> motherboards) {
        try (FileWriter writer = new FileWriter(ARCHIVO_MOTHERBOARD)) {
            gson.toJson(motherboards, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar motherboards en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    /**
     * Carga la lista completa de motherboards desde el archivo JSON.
     */
    public static ArrayList<MotherBoard> cargarMotherBoards() {
        try (FileReader reader = new FileReader(ARCHIVO_MOTHERBOARD)) {
            Type tipoLista = new TypeToken<ArrayList<MotherBoard>>() {}.getType();
            ArrayList<MotherBoard> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe, devolvemos una lista vacía
            return new ArrayList<>();
        }
    }

    /**
     * Devuelve el próximo ID disponible para una nueva motherboard.
     */
    public static int obtenerProximoId() {
        ArrayList<MotherBoard> motherboards = cargarMotherBoards();
        int maxId = 0;

        for (MotherBoard m : motherboards) {
            if (m.getIdComponente() > maxId) {
                maxId = m.getIdComponente();
            }
        }

        return maxId + 1;
    }

    /**
     * Agrega una nueva motherboard a la lista y guarda los cambios
     */
    public static void agregarMotherBoard(MotherBoard motherboard) {
        ArrayList<MotherBoard> motherboards = cargarMotherBoards();
        motherboards.add(motherboard);
        guardarMotherBoards(motherboards);
    }
}

