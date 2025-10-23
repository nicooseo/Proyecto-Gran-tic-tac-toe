//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Venta implements Serializable {

    private static int ultimoNroFactura = 1;
    private String fecha;
    private String nombreCliente;
    private int numeroFactura;
    private List<LibroVendido> librosVendidos;

    public Venta(String fecha, String nombreCliente) {
        this.fecha = fecha;
        this.nombreCliente = nombreCliente;
        this.numeroFactura = ultimoNroFactura;
        ultimoNroFactura++;
        librosVendidos = new ArrayList<>();

    }

    public static int getUltimoNroFactura() {
        return ultimoNroFactura;
    }

    public static void setUltimoNroFactura(int ultimoNroFactura) {
        Venta.ultimoNroFactura = ultimoNroFactura;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente = nombreCliente;
    }

    public int getNumeroFactura() {
        return numeroFactura;
    }

    public void setNumeroFactura(int numeroFactura) {
        this.numeroFactura = numeroFactura;
    }

    public List<LibroVendido> getLibrosVendidos() {
        return librosVendidos;
    }

    public void setLibrosVendidos(List<LibroVendido> librosVendidos) {
        this.librosVendidos = librosVendidos;
    }

    public LibroVendido buscarLibro(String isbn) {
        int i = 0;
        LibroVendido encontrado = null;
        while (i < librosVendidos.size() && encontrado == null) {
            Libro libro = librosVendidos.get(i).getLibro();
            if (libro.getIsbn().equals(isbn)) {
                encontrado = librosVendidos.get(i);
            }
            i++;
        }
        return encontrado;
    }

    public void agregar(Libro libro) {
        LibroVendido existeLibro = buscarLibro(libro.getIsbn());
        if (existeLibro == null) {
            LibroVendido libroVendido = new LibroVendido(libro);
            librosVendidos.add(libroVendido);
        } else {
            existeLibro.setEjemplas(existeLibro.getEjemplas() + 1);
        }
    }

    public double total() {
        double suma = 0;
        for (int i = 0; i < librosVendidos.size(); i++) {
            LibroVendido vendido = librosVendidos.get(i);
            suma = suma + vendido.total();
        }
        return suma;
    }

    public void anular() {
        for (LibroVendido libroVendido : librosVendidos) {
            Libro libro = libroVendido.getLibro();
            libro.devuelto(libroVendido.getEjemplas());
        }
    }

    public boolean equals(Object objeto) {
        return ((Venta) objeto).getNumeroFactura() == getNumeroFactura();
    }
}
