package com.example.reto_grupo3_futbol;

import com.google.gson.annotations.SerializedName;

public class Equipo {
    @SerializedName("id_equipo")
    private int id_equipo;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("pais_origen")
    private String pais_origen;

    @SerializedName("director")
    private String director;

    @SerializedName("estadio")
    private String estadio;

    @SerializedName("anio_fundacion")
    private int anio_fundacion;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("equipoimg_base64")
    private String equipoimg_base64;

    // IMPORTANTE: GSON no necesita el constructor manual,
    // pero puedes dejarlo si lo usas en otras partes.

    public int getId_equipo() { return id_equipo; }
    public String getNombre() { return nombre; }
    public String getPais_origen() { return pais_origen; }
    public String getDirector() { return director; }
    public String getEstadio() { return estadio; }
    public int getAnyo_fundacion() { return anio_fundacion; }
    public String getImagen() { return equipoimg_base64; }
    public String getDescripcion() { return descripcion; }
}