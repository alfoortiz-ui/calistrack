package cl.calistrack.model;

import java.util.ArrayList;

public abstract class Sesion {
    private String fecha;
    private int duracion;
    private ArrayList ejercicios;

    public Sesion() {
    }

    public Sesion(String fecha, int duracion, ArrayList ejercicios) {
        setFecha(fecha);
        setDuracion(duracion);
        setEjercicios(ejercicios);
    }

    public ArrayList getEjercicios() {
        return ejercicios;
    }

    public void setEjercicios(ArrayList ejercicios) {
        this.ejercicios = ejercicios;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        if (duracion<0) {
            throw new IllegalArgumentException("La duración debe ser mayor a 0");
        }
        this.duracion = duracion;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}

