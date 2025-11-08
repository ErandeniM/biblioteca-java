package com.erandeni.biblioteca;

import java.util.ArrayList;

public class Biblioteca {
    private ArrayList<Libro> todosLosLibros;


    public Biblioteca() {
        this.todosLosLibros = new ArrayList<>();
    }
    //creamos la manera de acceder a la lista
    public void agregarLibro(Libro libroAgregar) {
        todosLosLibros.add(libroAgregar);
    }

    public void mostrarLibros() {
        System.out.println("Libros de la Biblioteca:");
        if (todosLosLibros.isEmpty()) {
            System.out.println("No hay libros en la biblioteca:");
        } else {
            for (int i = 0; i < todosLosLibros.size(); i++) {
                System.out.println((i + 1) + ".- " + todosLosLibros.get(i).mostrarInfo());
            }
        }

    }
    //Utilizo esta para ver si el
public Libro buscarTituloDisponible(String tituloBuscado) {
        for (Libro libroBuscado : todosLosLibros) {
            if (libroBuscado.getTitulo().equals(tituloBuscado)) {
                return libroBuscado;
            }
        }
        return null;
}

    //metodo q busca por titulo
    public boolean buscarPorTitulo(String tituloBuscado) {
        System.out.println("Libro encontrado:  " + tituloBuscado);
        boolean encontrado = false;
        for (Libro libroBuscar : todosLosLibros) {
            if (libroBuscar.getTitulo().equalsIgnoreCase(tituloBuscado.toLowerCase())) {
                libroBuscar.mostrarInfo();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Libro no encontrado");
        }
        return encontrado;
    }

    public boolean bibliotecaVacia() {
        return todosLosLibros.isEmpty();
    }

}
