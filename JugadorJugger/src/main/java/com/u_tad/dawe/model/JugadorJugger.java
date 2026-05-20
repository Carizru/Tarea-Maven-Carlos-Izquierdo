package com.u_tad.dawe.model;

public class JugadorJugger {
    
    // Atributos del Guerrero
    private String nombre;
    private int dorsal;
    private int kilosGolpeados;
    private int paradas;
    private double tiempoEnCampo;

    // Habilidades esenciales: Constructor con nombre y dorsal
    public JugadorJugger(String nombre, int dorsal) {
        this.nombre = nombre;
        this.dorsal = dorsal;
        this.kilosGolpeados = 0;
        this.paradas = 0;
        this.tiempoEnCampo = 0.0;
    }

    // Setters para las estadísticas
    public void setKilosGolpeados(int kilosGolpeados) {
        this.kilosGolpeados = kilosGolpeados;
    }

    public void setParadas(int paradas) {
        this.paradas = paradas;
    }

    public void setTiempoEnCampo(double tiempoEnCampo) {
        this.tiempoEnCampo = tiempoEnCampo;
    }

    // Getters (los necesitaremos en los próximos capítulos para el equipo)
    public String getNombre() {
        return nombre;
    }

    public int getDorsal() {
        return dorsal;
    }

    public int getKilosGolpeados() {
        return kilosGolpeados;
    }

    public int getParadas() {
        return paradas;
    }

    public double getTiempoEnCampo() {
        return tiempoEnCampo;
    }

    // toString() para registrar su ficha en el historial del clan
    @Override
    public String toString() {
        return "Guerrero: " + nombre + " (#" + dorsal + ") | " +
               "Kilos Golpeados: " + kilosGolpeados + " | " +
               "Paradas: " + paradas + " | " +
               "Tiempo en Campo: " + tiempoEnCampo + " min";
    }
}
