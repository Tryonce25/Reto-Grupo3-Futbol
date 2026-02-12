package com.example.reto_grupo3_futbol;

public class Jugador {
    private int id_jugador;
    private String nombre;
    private int edad;
    private String nacionalidad;
    private String posicion;
    private int id_equipo;
    private String descripcion;
    private String imagen; // Base64

    public Jugador(int id_jugador, String nombre, int edad, String nacionalidad, String posicion, int id_equipo, String descripcion, String imagen) {
        this.id_jugador = id_jugador;
        this.nombre = nombre;
        this.edad = edad;
        this.nacionalidad = nacionalidad;
        this.posicion = posicion;
        this.id_equipo = id_equipo;
        this.descripcion = descripcion;
        this.imagen = imagen;
    }

    // Todos los Getters
    public int getId_jugador() {
        return id_jugador;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public String getPosicion() {
        return posicion;
    }

    public int getId_equipo() {
        return id_equipo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public String getImagen() {
        return imagen;
    }
}