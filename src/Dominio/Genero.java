//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import java.io.Serializable;

public class Genero  implements Serializable{
    private  String nombre;
    private String descripcion;

    public Genero(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
   
    public String toString()
    {
        return nombre+","+descripcion;
    }
}
