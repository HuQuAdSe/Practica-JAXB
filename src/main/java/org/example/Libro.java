package org.example;

import jakarta.xml.bind.annotation.XmlType;

// Define el orden en que los campos apareceran en el XML
@XmlType(propOrder = {"autor", "titulo", "editorial", "precio", "isbn"})
public class Libro {

    private String autor;       // Nombre del autor del libro
    private String titulo;      // Titulo del libro
    private String editorial;   // Editorial que publica el libro
    private String precio;      // Precio del libro (guardado como String)
    private String isbn;        // Codigo ISBN del libro

    // Constructor con parametros: permite crear un libro con todos sus datos
    public Libro(String autor, String titulo, String editorial, String precio, String isbn) {
        this.autor = autor;
        this.titulo = titulo;
        this.editorial = editorial;
        this.precio = precio;
        this.isbn = isbn;
    }

    // Constructor vacio requerido por JAXB para poder crear objetos automaticamente desde el XML
    public Libro() {
    }

    public String getAutor() {          // Devuelve el nombre del autor
        return autor;
    }

    public void setAutor(String autor) { // Asigna el nombre del autor
        this.autor = autor;
    }

    public String getTitulo() {         // Devuelve el titulo del libro
        return titulo;
    }

    public void setTitulo(String titulo) { // Asigna el titulo del libro
        this.titulo = titulo;
    }

    public String getIsbn() {           // Devuelve el codigo ISBN
        return isbn;
    }

    public void setIsbn(String isbn) {  // Asigna el codigo ISBN
        this.isbn = isbn;
    }

    public String getPrecio() {         // Devuelve el precio
        return precio;
    }

    public void setPrecio(String precio) { // Asigna el precio
        this.precio = precio;
    }

    public String getEditorial() {      // Devuelve la editorial
        return editorial;
    }

    public void setEditorial(String editorial) { // Asigna la editorial
        this.editorial = editorial;
    }

    @Override
    public String toString() {          // Devuelve los datos del libro en formato visual simple
        return "-----" + autor + "-----\n" +
                "-----" + titulo + "-----\n" +
                "-----" + editorial + "-----\n" +
                "-----" + isbn + "-----\n";
    }

    public String toString2() {         // Devuelve los datos del libro en una sola linea mas legible
        return "autor: " + autor +
                ", titulo: " + titulo +
                ", editorial: " + editorial +
                ", precio: " + precio;
    }
}
