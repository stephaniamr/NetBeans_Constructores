package com.mycompany.claselibroo1;

public class ClaseLibroo1 {

    private String titulo;
    private String autor;
    private int nroPaginas;

    public ClaseLibroo1(String titulo, String autor, int nroPaginas) {
        this.titulo = titulo;
        this.autor = autor;
        this.nroPaginas = nroPaginas;
    }

//GETTER Y SETTER
    //recube y modifica el dato de ese campo
    public void settitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setautor(String autor) {
        this.autor = autor;
    }

    public void setnroPaginas(int nroPaginas) {
        this.nroPaginas = nroPaginas;

    }

    //retornar datos
    public String gettitulo() {
        return titulo;
    }

    public String getautor() {
        return autor;
    }

    public int getnroPaginas() {
        return nroPaginas;
    }

    public void mostrarResumen() {
        System.out.println("El titulo del libro es: " + titulo);
        System.out.println("El autor del libro es : " + autor);

    }

    public boolean esLargo(int nroPaginas) {
        return nroPaginas >= 300;

    }

    public static void main(String[] args) {

    }
}
