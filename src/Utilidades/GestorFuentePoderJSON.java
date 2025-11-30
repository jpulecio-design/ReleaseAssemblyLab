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
import modelo.FuenteDePoder;

/**
 *
 * @author elkal
 */
public class GestorFuentePoderJSON {

    private static final String ARCHIVO_FUENTES = "fuentesdepoder.json";
    private static final Gson gson = new Gson();

    public static void guardarFuentesPoder(ArrayList<FuenteDePoder> fuentes) {
        try (FileWriter writer = new FileWriter(ARCHIVO_FUENTES)) {
            gson.toJson(fuentes, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar fuentes en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static ArrayList<FuenteDePoder> cargarFuentesPoder() {
        try (FileReader reader = new FileReader(ARCHIVO_FUENTES)) {
            Type tipoLista = new TypeToken<ArrayList<FuenteDePoder>>() {
            }.getType();
            ArrayList<FuenteDePoder> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    public static int obtenerProximoId() {
        ArrayList<FuenteDePoder> fuentes = cargarFuentesPoder();
        int maxId = 0;

        for (FuenteDePoder f : fuentes) {
            if (f.getIdComponente() > maxId) {
                maxId = f.getIdComponente();
            }
        }

        return maxId + 1;
    }

    public static void agregarFuentePoder(FuenteDePoder fuente) {
        ArrayList<FuenteDePoder> fuentes = cargarFuentesPoder();
        fuentes.add(fuente);
        guardarFuentesPoder(fuentes);
    }
}
