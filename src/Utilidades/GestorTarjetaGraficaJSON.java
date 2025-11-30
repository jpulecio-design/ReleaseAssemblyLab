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
import modelo.TarjetaGrafica;

public class GestorTarjetaGraficaJSON {

    private static final String ARCHIVO_TARJETASGRAFICAS = "tarjetasgraficas.json";
    private static final Gson gson = new Gson();

    public static void guardarTarjetasGraficas(ArrayList<TarjetaGrafica> tarjetasgraficas) {
        try (FileWriter writer = new FileWriter(ARCHIVO_TARJETASGRAFICAS)) {
            gson.toJson(tarjetasgraficas, writer);
        } catch (IOException e) {
            System.err.println("Error al guardar tarjetas graficas en JSON: " + e.getMessage());
            e.printStackTrace();
        }
    }

    public static ArrayList<TarjetaGrafica> cargarTarjetasGraficas() {
        try (FileReader reader = new FileReader(ARCHIVO_TARJETASGRAFICAS)) {
            Type tipoLista = new TypeToken<ArrayList<TarjetaGrafica>>() {
            }.getType();
            ArrayList<TarjetaGrafica> lista = gson.fromJson(reader, tipoLista);
            return (lista != null) ? lista : new ArrayList<>();
        } catch (IOException e) {
            // Si el archivo no existe no se trata como error
            return new ArrayList<>();
        }
    }

    public static int obtenerProximoId() {
        ArrayList<TarjetaGrafica> tarjetasgraficas = cargarTarjetasGraficas();
        int maxId = 0;

        for (TarjetaGrafica t : tarjetasgraficas) {
            if (t.getIdComponente() > maxId) {
                maxId = t.getIdComponente();
            }
        }

        return maxId + 1;
    }

    public static void agregarTarjetaGrafica(TarjetaGrafica tarjetagrafica) {
        ArrayList<TarjetaGrafica> tarjetasgraficas = cargarTarjetasGraficas();
        tarjetasgraficas.add(tarjetagrafica);
        guardarTarjetasGraficas(tarjetasgraficas);
    }
}
