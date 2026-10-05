package org.laboratorio4.service;

import com.google.gson.*;
import org.laboratorio4.dto.ReporteOcupacionDTO;
import org.laboratorio4.model.Habitacion;
import org.laboratorio4.model.HabitacionEstandar;
import org.laboratorio4.model.SuiteLujo;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class GestorHotel implements RepositorioGenerico<Habitacion> {

    private List<Habitacion> habitaciones = new ArrayList<>();

    @Override
    public void agregar(Habitacion elemento) {
        habitaciones.add(elemento);
    }

    @Override
    public List<Habitacion> obtenerTodos() {
        return habitaciones;
    }

    @Override
    public void guardarEnJSON(String ruta) {
        // ...
    }

    @Override
    public void cargarDesdeJSON(String ruta) {
        // ...
    }

    
    public ReporteOcupacionDTO generarReporte() {

        int habitacionesTotales = habitaciones.size();
        int habitacionesOcupadas = 0;
        double ingresoDiarioProyectado = 0.0;

        for (Habitacion habitacion : habitaciones) {

            if (habitacion.isOcupada()) {

                habitacionesOcupadas++;

                ingresoDiarioProyectado +=
                        habitacion.calcularPrecioNoche();
            }
        }

        return new ReporteOcupacionDTO(
                habitacionesTotales,
                habitacionesOcupadas,
                ingresoDiarioProyectado
        );
    }

    
    private static class HabitacionAdapter
            implements JsonSerializer<Habitacion>,
            JsonDeserializer<Habitacion> {

        // ...
    }
}