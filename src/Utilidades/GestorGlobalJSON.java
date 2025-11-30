package Utilidades;

import java.util.ArrayList;
import modelo.Procesador;
import modelo.DiscoDuro;
import modelo.FuenteDePoder;
import modelo.TarjetaGrafica;
import modelo.Torre;
import modelo.MemoriaRam;
import modelo.MotherBoard;

public class GestorGlobalJSON {

    // Guarda todos los tipos de datos JSON en una sola llamada
    public static void guardarTodo() {
        System.out.println("Guardando todos los datos...");

        //Guardar Procesadores
        ArrayList<Procesador> procesadores = GestorProcesadoresJSON.cargarProcesadores();
        GestorProcesadoresJSON.guardarProcesadores(procesadores);

        // Guardar Discos duros
        ArrayList<DiscoDuro> discos = GestorDiscoDuroJSON.cargarDiscosDuros();
        GestorDiscoDuroJSON.guardarDiscosDuros(discos);

        ArrayList<TarjetaGrafica> tarjetasgraficas = GestorTarjetaGraficaJSON.cargarTarjetasGraficas();
        GestorTarjetaGraficaJSON.guardarTarjetasGraficas(tarjetasgraficas);

        ArrayList<Torre> torres = GestorTorreJSON.cargarTorres();
        GestorTorreJSON.guardarTorres(torres);

        ArrayList<MemoriaRam> memorias = GestorRAMJSON.cargarRAM();
        GestorRAMJSON.guardarRAM(memorias);

        ArrayList<FuenteDePoder> fuentes = GestorFuentePoderJSON.cargarFuentesPoder();
        GestorFuentePoderJSON.guardarFuentesPoder(fuentes);

        ArrayList<MotherBoard> motherboards = GestorMotherBoardJSON.cargarMotherBoards();
        GestorMotherBoardJSON.guardarMotherBoards(motherboards);

        System.out.println(" Todos los datos han sido guardados correctamente.");
    }
}
