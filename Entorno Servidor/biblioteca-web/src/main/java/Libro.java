/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author daw2
 */
public class Libro {

    private int id;
    private String titulo;
    private String autor;
    private int paginas;
    private Double puntuacion;

    public Libro(int id, String titulo, String autor, int paginas, Double puntuacion) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.paginas = paginas;
        this.puntuacion = puntuacion;
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getPaginas() {
        return paginas;
    }

    public Double getPuntuacion() {
        return puntuacion;
    }

    

}
