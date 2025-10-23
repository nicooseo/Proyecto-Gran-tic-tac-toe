//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;


public class Autor  implements Serializable{
    private String nombre;
    private String nacionalidad;
    List<Genero> listaGenero;
    public Autor(String nombre, String nacionalidad, List<Genero> listaGenero) {
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.listaGenero = listaGenero;
    }

    public List<Genero> getListaGenero() {
        return listaGenero;
    }

    public void setListaGenero(List<Genero> listaGenero) {
        this.listaGenero = listaGenero;
    }

    // Getter para el nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para la nacionalidad
    public String getNacionalidad() {
        return nacionalidad;
    }

    // Setter para la nacionalidad
    public void setNacionalidad(String nacionalidad) {
        this.nacionalidad = nacionalidad;
    }

    public boolean contiene(Genero genero) {
        return listaGenero.contains(genero);
    }
    
    public String toString()
    {
        return nombre+ "," + nacionalidad;
    }
}
