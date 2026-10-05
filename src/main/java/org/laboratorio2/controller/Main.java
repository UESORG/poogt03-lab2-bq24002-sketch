package org.laboratorio4.controller;

import org.laboratorio4.dto.ReporteOcupacionDTO;
import org.laboratorio4.model.Habitacion;
import org.laboratorio4.model.HabitacionEstandar;
import org.laboratorio4.model.SuiteLujo;
import org.laboratorio4.service.GestorHotel;

public class Main {

    public static void main(String[] args) {

        GestorHotel gestorHotel = new GestorHotel();

        // 2 Habitaciones Estándar
        Habitacion estandar1 =
                new HabitacionEstandar(
                        101,
                        50.0,
                        true
                );

        Habitacion estandar2 =
                new HabitacionEstandar(
                        102,
                        50.0,
                        false
                );

        // 2 Suites de Lujo
        Habitacion suite1 =
                new SuiteLujo(
                        201,
                        150.0,
                        true
                );

        Habitacion suite2 =
                new SuiteLujo(
                        202,
                        150.0,
                        false
                );

        // Agregar habitaciones
        gestorHotel.agregar(estandar1);
        gestorHotel.agregar(estandar2);
        gestorHotel.agregar(suite1);
        gestorHotel.agregar(suite2);

        // Marcar 2 habitaciones como ocupadas
        estandar1.setOcupada(true);
        suite1.setOcupada(true);

        // Guardar en JSON
        gestorHotel.guardarEnJSON("hotel.json");

        System.out.println("Hotel guardado correctamente.");

        // Limpiar el estado
        gestorHotel.obtenerTodos().clear();

        System.out.println(
                "Habitaciones después de limpiar: "
                        + gestorHotel.obtenerTodos().size()
        );

        // Cargar nuevamente
        gestorHotel.cargarDesdeJSON("hotel.json");

        System.out.println(
                "Hotel cargado correctamente."
        );

        // Generar reporte
        ReporteOcupacionDTO reporte =
                gestorHotel.generarReporte();

        // Mostrar reporte
        System.out.println();
        System.out.println("===== REPORTE DE OCUPACIÓN =====");
        System.out.println(
                "Habitaciones totales: "
                        + reporte.getHabitacionesTotales()
        );

        System.out.println(
                "Habitaciones ocupadas: "
                        + reporte.getHabitacionesOcupadas()
        );

        System.out.println(
                "Ingreso diario proyectado: $"
                        + reporte.getIngresoDiarioProyectado()
        );
    }
}