/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author daw2
 */
public class ResumenVideoteca {

    private int total;
    private double mediaDuracion;
    private double duracionMin;
    private double duracionMax;

    public ResumenVideoteca(int total, double mediaDuracion, double duracionMin, double duracionMax) {
        this.total = total;
        this.mediaDuracion = mediaDuracion;
        this.duracionMin = duracionMin;
        this.duracionMax = duracionMax;
    }

    public int getTotal() {
        return total;
    }

    public double getMediaDuracion() {
        return mediaDuracion;
    }

    public double getDuracionMin() {
        return duracionMin;
    }

    public double getDuracionMax() {
        return duracionMax;
    }

}
