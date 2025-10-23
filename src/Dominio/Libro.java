//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import java.io.File;
import java.io.Serializable;

public class Libro  implements Serializable{
    private String isbn;
    private String titulo;
    public Editorial editorial;
    public Genero genero;
    public Autor autor;
    private double precioCosto;
    private double precioVenta;
    private int stock;
    private String foto;

    // Constructor
    public Libro(String isbn, String titulo, Editorial editorial, Genero genero, Autor autor,
                 double precioCosto, double precioVenta, int stock, String foto) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.editorial = editorial;
        this.genero = genero;
        this.autor = autor;
        this.precioCosto = precioCosto;
        this.precioVenta = precioVenta;
        this.stock = stock;
        this.foto = foto;
    }

    // Getters y Setters
    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public Editorial getEditorial() {
        return editorial;
    }

    public void setEditorial(Editorial editorial) {
        this.editorial = editorial;
    }

    public Genero getGenero() {
        return genero;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    public double getPrecioCosto() {
        return precioCosto;
    }

    public void setPrecioCosto(double precioCosto) {
        if (precioCosto >= 0) {
            this.precioCosto = precioCosto;
        }
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        if (precioVenta >= 0) {
            this.precioVenta = precioVenta;
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public String getFoto() {
        return foto;
    }

    public void setFoto(String foto) {
        this.foto = foto;
    }
    public String toString()
    {
        return isbn + "," + titulo;
    }

    public void devuelto(int ejemplares) {
        stock=stock+ejemplares;
    }
}
