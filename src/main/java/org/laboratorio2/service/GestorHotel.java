package org.laboratorio2.service;

import com.google.gson.*;
import org.laboratorio2.dto.ReporteOcupacionDTO;
import org.laboratorio2.model.Habitacion;
import org.laboratorio2.model.HabitacionEstandar;
import org.laboratorio2.model.SuiteLujo;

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
    Gson gson = new GsonBuilder()
            .registerTypeHierarchyAdapter(
                    Habitacion.class,
                    new HabitacionAdapter()
            )
            .setPrettyPrinting()
            .create();

    try (FileWriter writer = new FileWriter(ruta)) {
        gson.toJson(habitaciones, writer);
        System.out.println("Hotel guardado correctamente.");
    } catch (IOException e) {
        e.printStackTrace();
    }
}

@Override
public void cargarDesdeJSON(String ruta) {
    Gson gson = new GsonBuilder()
            .registerTypeHierarchyAdapter(
                    Habitacion.class,
                    new HabitacionAdapter()
            )
            .create();

    try (FileReader reader = new FileReader(ruta)) {

        Type tipoLista =
                new com.google.gson.reflect.TypeToken<List<Habitacion>>() {}.getType();

        List<Habitacion> habitacionesCargadas =
                gson.fromJson(reader, tipoLista);

        habitaciones.clear();

        if (habitacionesCargadas != null) {
            habitaciones.addAll(habitacionesCargadas);
        }

    } catch (IOException e) {
        e.printStackTrace();
    }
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
        implements JsonSerializer<Habitacion>, JsonDeserializer<Habitacion> {

    @Override
    public JsonElement serialize(
            Habitacion habitacion,
            Type typeOfSrc,
            JsonSerializationContext context) {

        JsonObject jsonObject = new JsonObject();

        jsonObject.addProperty("numero", habitacion.getNumero());
        jsonObject.addProperty("precioBase", habitacion.getPrecioBase());
        jsonObject.addProperty("ocupada", habitacion.isOcupada());

        if (habitacion instanceof HabitacionEstandar) {

            HabitacionEstandar estandar =
                    (HabitacionEstandar) habitacion;

            jsonObject.addProperty("tipo", "ESTANDAR");
            jsonObject.addProperty(
                    "incluyeDesayuno",
                    estandar.isIncluyeDesayuno()
            );

        } else if (habitacion instanceof SuiteLujo) {

            SuiteLujo suite =
                    (SuiteLujo) habitacion;

            jsonObject.addProperty("tipo", "SUITE_LUJO");
            jsonObject.addProperty(
                    "tieneJacuzzi",
                    suite.isTieneJacuzzi()
            );
        }

        return jsonObject;
    }

    @Override
    public Habitacion deserialize(
            JsonElement json,
            Type typeOfT,
            JsonDeserializationContext context)
            throws JsonParseException {

        JsonObject jsonObject = json.getAsJsonObject();

        String tipo = jsonObject
                .get("tipo")
                .getAsString();

        int numero = jsonObject
                .get("numero")
                .getAsInt();

        double precioBase = jsonObject
                .get("precioBase")
                .getAsDouble();

        boolean ocupada = jsonObject
                .get("ocupada")
                .getAsBoolean();

        Habitacion habitacion;

        if (tipo.equals("ESTANDAR")) {

            boolean incluyeDesayuno = jsonObject
                    .get("incluyeDesayuno")
                    .getAsBoolean();

            habitacion = new HabitacionEstandar(
                    numero,
                    precioBase,
                    incluyeDesayuno
            );

        } else if (tipo.equals("SUITE_LUJO")) {

            boolean tieneJacuzzi = jsonObject
                    .get("tieneJacuzzi")
                    .getAsBoolean();

            habitacion = new SuiteLujo(
                    numero,
                    precioBase,
                    tieneJacuzzi
            );

        } else {

            throw new JsonParseException(
                    "Tipo de habitación desconocido: " + tipo
            );
        }

        habitacion.setOcupada(ocupada);

        return habitacion;
    }
  }
    
}
