package com.example.reto_grupo3_futbol;

public class Equipo {
    private int id_equipo;
    private String nombre;
    private String pais_origen;
    private String director;
    private String estadio;
    private int anyo_fundacion;
    private String imagen; // Base64

    public Equipo(int id_equipo, String nombre, String pais_origen, String director, String estadio, int anyo_fundacion, String imagen) {
        this.id_equipo = id_equipo;
        this.nombre = nombre;
        this.pais_origen = pais_origen;
        this.director = director;
        this.estadio = estadio;
        this.anyo_fundacion = anyo_fundacion;
        this.imagen = imagen;
    }

    // Todos los Getters
    public int getId_equipo() {
        return id_equipo;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPais_origen() {
        return pais_origen;
    }

    public String getDirector() {
        return director;
    }

    public String getEstadio() {
        return estadio;
    }

    public int getAnyo_fundacion() {
        return anyo_fundacion;
    }

    public String getImagen() {
        return imagen;
    }
}