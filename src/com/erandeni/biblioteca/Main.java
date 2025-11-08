/**
 * 📋 Tu Misión: Crear un Sistema de Biblioteca
 * <p>
 * Crea un sistema simple para gestionar libros en una biblioteca usando POO.
 * Requisitos:
 * <p>
 * 1. Clase Libro con:
 * Atributos: título, autor, número de páginas, prestado (boolean)
 * Constructor que reciba título, autor y páginas
 * Métodos:
 * prestar() - marca el libro como prestado
 * devolver() - marca el libro como disponible
 * mostrarInfo() - muestra toda la información del libro
 * 2. Clase Biblioteca con:
 * Atributo: array de libros
 * Métodos:
 * agregarLibro(Libro libro) - añade un libro a la biblioteca
 * mostrarLibros() - muestra todos los libros
 * buscarPorTitulo(String titulo) - busca libros por título
 */

package com.erandeni.biblioteca;

import java.sql.SQLOutput;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String tituloAgregar;
        String autorAgregar;
        String tituloBuscar;
        boolean continuar = true;
        int numeroPaginasAgregar;
        int opcionMenu;

        //Creamos una cochera en lugard del array
        Biblioteca biblioteca = new Biblioteca();

        System.out.println("La biblioteca funciona correctamente");
        System.out.println("---------BIENVENIDOS A LA BIBLIOTECA------------");
//AGREGANDO LIBROS A LA BIBLIOTECA
        do {
            System.out.println("Seleccione una opcion del menu: ");
            System.out.println("1. Agregar libro");
            System.out.println("2. Buscar libro");
            System.out.println("3. Listar libros");
            System.out.println("4. Pedir libro prestado");
            System.out.println("5. Devolver libro");
            System.out.println("6. Salir");
            opcionMenu = input.nextInt();
            input.nextLine();
            switch (opcionMenu) {
                case 1:
                    System.out.println("------AGREGAR LIBRO------");
                    System.out.println("Titulo del libro:");
                    tituloAgregar = input.nextLine();
                    System.out.println("Autor del libro:");
                    autorAgregar = input.nextLine();
                    System.out.println("Numero de paginas:");
                    numeroPaginasAgregar = input.nextInt();

                    Libro nuevoLibro = new Libro(tituloAgregar, autorAgregar, numeroPaginasAgregar);
                    biblioteca.agregarLibro(nuevoLibro);

                    break;
                case 2:
                    System.out.println("--------BUSCAR LIBRO--------");
                    System.out.println("Titulo del libro que desea buscar:");
                    tituloBuscar = input.nextLine();
                    biblioteca.buscarPorTitulo(tituloBuscar);
                    break;
                case 3:
                    System.out.println("--------MOSTRAR LIBROS--------");
                    biblioteca.mostrarLibros();
                    break;
                case 4:
                    System.out.println("--------SOLICITAR PRESTAMO--------");

                    if (!biblioteca.bibliotecaVacia()) {
                        System.out.println("Titulo del libro que solicita: ");
                        String libroSolicitado = input.nextLine();
                        Libro libroEncontrado = biblioteca.buscarTituloDisponible(libroSolicitado);

                        if (libroEncontrado == null) {
                            System.out.println("Libro no encontrado");
                        } else if (libroEncontrado.estaPrestado()) {
                            System.out.println("El libro " + libroEncontrado.getTitulo() + " no esta disponible");
                        } else {
                            System.out.println("El libro " + libroEncontrado.getTitulo() + " esta disponible");
                            libroEncontrado.prestar();
                        }
                    } else {
                        System.out.println("No hay libros disponibles en la biblioteca.");
                    }
                    break;
                case 5:
                    System.out.println("--------DEVOLUCION DE LIBRO--------");

                    if (!biblioteca.bibliotecaVacia()) {
                        System.out.println("Titulo del libro que solicita: ");
                        String libroSolicitado = input.nextLine();
                        Libro libroEncontrado = biblioteca.buscarTituloDisponible(libroSolicitado);

                        if (libroEncontrado == null) {
                            System.out.println("Libro no encontrado");
                        } else if (libroEncontrado.estaPrestado()) {
                            System.out.println("El libro " + libroEncontrado.getTitulo() + " ahora esta disponible");
                        } else {
                            System.out.println("El libro " + libroEncontrado.getTitulo() + " ya estaba disponible");
                            libroEncontrado.devolver();
                        }
                    } else {
                        System.out.println("No hay libros disponibles en la biblioteca.");
                    }
                    break;
                    case 6:
                        System.out.println("Saliendo de la biblioteca...");
                default:
                    System.out.println("Opcion invalida, seleccione una opcion del 1 al 6.");
            break;
            } //cierre del switch
        } while (opcionMenu != 6);
    }
}
