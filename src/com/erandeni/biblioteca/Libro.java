package com.erandeni.biblioteca;


public class Libro {
    /**
     *declaro mis variables
     *  atributos del libro
     */
    String titulo;
    String autor;
    int numeroPaginas;
    boolean prestado;
/**Constructor que recibe titulo autor y paginas
 */
public Libro(String titulo, String autor, int numeroPaginas) {
    this.titulo = titulo.toLowerCase();
    this.autor = autor;
    this.numeroPaginas = numeroPaginas;
    this.prestado = false;
}
    /** Declaro los metodos del libro
     */
    public boolean estaPrestado() {
        return this.prestado;
    }

public void prestar() {
    prestado = true;
    System.out.println("Se te ha prestado el libro: " + titulo);
}

public void devolver() {
prestado = false;
    System.out.println("El libro "+ titulo + " se ha devuelto.");
}



public String mostrarInfo() {
   return "Titulo: " + titulo + " Autor: " + autor + " Numero Paginas: " + numeroPaginas +  " Prestado: " + prestado;
}
public String getTitulo() { return titulo; }

}
