//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import java.io.Serializable;

public class Editorial  implements Serializable{
    private String nombre;
    private String pais;

    public Editorial(String nombre, String pais) {
        this.nombre = nombre;
        this.pais = pais;
    }

    // Getter para el nombre
    public String getNombre() {
        return nombre;
    }

    // Setter para el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Getter para la pais
    public String getPais() {
        return pais;
    }

    // Setter para la pais
    public void setPais(String pais) {
        this.pais = pais;
    }
    public String toString()
    {
        return nombre;
    }
}
