package org.laboratorio4.model;

public class HabitacionEstandar extends Habitacion {

    private boolean incluyeDesayuno;

    public HabitacionEstandar(
            int numero,
            double precioBase,
            boolean incluyeDesayuno) {

        super(numero, precioBase);
        this.incluyeDesayuno = incluyeDesayuno;
    }

    public boolean isIncluyeDesayuno() {
        return incluyeDesayuno;
    }

    public void setIncluyeDesayuno(boolean incluyeDesayuno) {
        this.incluyeDesayuno = incluyeDesayuno;
    }

    @Override
    public double calcularPrecioNoche() {

        if (incluyeDesayuno) {
            return precioBase + 15.0;
        }

        return precioBase;
    }
}