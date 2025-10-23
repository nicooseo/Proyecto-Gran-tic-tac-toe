//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import java.io.Serializable;


public class LibroVendido  implements Serializable{
    private Libro libro;
    private int ejemplas;

    public LibroVendido(Libro libro) {
        this.libro = libro;
        this.ejemplas = 1;
    }

    public Libro getLibro() {
        return libro;
    }

    public void setLibro(Libro libro) {
        this.libro = libro;
    }

    public int getEjemplas() {
        return ejemplas;
    }

    public void setEjemplas(int ejemplas) {
        this.ejemplas = ejemplas;
    }

    @Override
    public boolean equals(Object objeto)
    {
        return ((LibroVendido)objeto).getLibro().getIsbn().equals(getLibro().getIsbn());
    }
    
    public String toString(){
       return ejemplas +"-" +libro.getTitulo()+"-"+libro.getPrecioVenta();
    
}

    public double total() {
        return libro.getPrecioVenta()*ejemplas;
    }
    
}
