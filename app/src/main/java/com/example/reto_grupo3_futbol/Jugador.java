package com.example.reto_grupo3_futbol;

import com.google.gson.annotations.SerializedName;

public class Jugador {
    @SerializedName("id_jugador")
    private int id_jugador;

    @SerializedName("nombre")
    private String nombre;

    @SerializedName("edad")
    private int edad;

    @SerializedName("nacionalidad")
    private String nacionalidad;

    @SerializedName("posicion")
    private String posicion;

    @SerializedName("id_equipo")
    private int id_equipo;

    @SerializedName("descripcion")
    private String descripcion;

    @SerializedName("jugadorimg_base64")
    private String jugadorimg_base64;

    // GSON will use this empty constructor or reflection to fill fields
    public Jugador() {}

    // Your existing Getters
    public int getId_jugador() { return id_jugador; }
    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public String getNacionalidad() { return nacionalidad; }
    public String getPosicion() { return posicion; }
    public int getId_equipo() { return id_equipo; }
    public String getDescripcion() { return descripcion; }
    public String getImagen() { return jugadorimg_base64; }
}