//Ignacio Gutiérrez (251779) Nicolás Seoane (325313)

package Dominio;

import Persistencia.Exportar;
import Persistencia.PersistenciaSistema;
import java.io.File;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Observable;
import java.util.logging.Level;
import java.util.logging.Logger;

public class Sistema extends Observable implements Serializable{

    private List<Libro> libros = new ArrayList<>();
    private List<Autor> autores = new ArrayList<>();
    private List<Editorial> editoriales = new ArrayList<>();
    private List<Genero> generos = new ArrayList<>();
    private List<Venta> ventas = new ArrayList<>();

    public Sistema() {

    }

    // Métodos para buscar por nombre (se asume que los nombres son únicos)
    public Autor buscarAutorPorNombre(String nombre) {
        for (Autor autor : autores) {
            if (autor.getNombre().equalsIgnoreCase(nombre)) {
                return autor;
            }
        }
        return null; // No se encontró el autor
    }

    public void precarga() {
        editoriales.add(new Editorial("Editorial A", "Uruguay"));
        editoriales.add(new Editorial("Editorial B", "Uruguay"));

        generos.add(new Genero("Terro", "descripcion terror"));
        generos.add(new Genero("Policial", "descripcion policial)"));

        autores.add(new Autor("Autor 1", "Uruguay", generos));
        autores.add(new Autor("Autor 2", "Uruguay", generos));

    }

    public Editorial buscarEditorialPorNombre(String nombre) {
        for (Editorial editorial : editoriales) {
            if (editorial.getNombre().equalsIgnoreCase(nombre)) {
                return editorial;
            }
        }
        return null; // No se encontró la editorial
    }

    public Genero buscarGeneroPorNombre(String nombre) {
        for (Genero genero : generos) {
            if (genero.getNombre().equalsIgnoreCase(nombre)) {
                return genero;
            }
        }
        return null; // No se encontró el género
    }

    public Libro buscarLibroPorTitulo(String titulo) {
        for (Libro libro : libros) {
            if (libro.getTitulo().equalsIgnoreCase(titulo)) {
                return libro;
            }
        }
        return null; // No se encontró el libro
    }

    // Métodos para eliminar por nombre
    public boolean eliminarAutorPorNombre(String nombre) {
        Autor autor = buscarAutorPorNombre(nombre);
        if (autor != null) {
            autores.remove(autor);
            return true;
        }
        return false; // No se encontró el autor
    }

    public boolean eliminarEditorialPorNombre(String nombre) {
        Editorial editorial = buscarEditorialPorNombre(nombre);
        if (editorial != null) {
            editoriales.remove(editorial);
            return true;
        }
        return false; // No se encontró la editorial
    }

    public boolean eliminarGeneroPorNombre(String nombre) {
        Genero genero = buscarGeneroPorNombre(nombre);
        if (genero != null) {
            generos.remove(genero);
            return true;
        }
        return false; // No se encontró el género
    }

    public boolean eliminarLibroPorTitulo(String titulo) {
        Libro libro = buscarLibroPorTitulo(titulo);
        if (libro != null) {
            libros.remove(libro);
            return true;
        }
        return false; // No se encontró el libro
    }

    // Métodos para obtener listas
    public List<Libro> getLibros() {
        return libros;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public List<Editorial> getEditoriales() {
        return editoriales;
    }

    public List<Genero> getGeneros() {
        return generos;
    }

    public void agregar(Editorial editorial) throws Exception {
        Editorial editorialEncontrado = buscarEditorialPorNombre(editorial.getNombre());
        if (editorialEncontrado == null) {
            editoriales.add(editorial);
        } else {
            throw new Exception("La editorial ya existe");
        }

    }

    public void agregar(Genero genero) throws Exception {
        Genero generoEncontrado = buscarGeneroPorNombre(genero.getNombre());
        if (generoEncontrado == null) {
            generos.add(genero);
            setChanged();
            notifyObservers();
        } else {
            throw new Exception("El genero ya existe");
        }

    }

    public void agregar(Autor autor) throws Exception {
        Autor autorEncontrado = buscarAutorPorNombre(autor.getNombre());
        if (autorEncontrado == null) {
            autores.add(autor);
        } else {
            throw new Exception("El autor ya existe");
        }

    }

    public boolean hayGenero() {
        return !generos.isEmpty();
    }

    public List<Autor> getAutores(Genero genero) {
        List<Autor> listaAutores = new ArrayList<>();

        for (Autor autor : autores) {
            if (autor.contiene(genero)) {
                listaAutores.add(autor);
            }

        }

        return listaAutores;
    }

    public List<Genero> getGenerosConAutor() {
        List<Genero> listado = new ArrayList<>();
        for (Genero genero : generos) {
            boolean encontro = false;
            for (Autor autor : autores) {
                if (autor.contiene(genero)) {
                    encontro = true;
                }
            }
            if (encontro) {
                listado.add(genero);
            }
        }
        return listado;
    }

    public boolean existeGeneroConAutor() {
        List<Genero> generosConAutor = getGenerosConAutor();
        return !generosConAutor.isEmpty();

    }

    public boolean hayEditorial() {
        return !editoriales.isEmpty();
    }

    public void agregar(Libro libro) throws Exception {
        Libro encontrado = buscarLibroPorISBN(libro.getIsbn());
        if (encontrado == null) {
            if(libro.getFoto()!="")
            {
                File carpeta=new File("src/imagen");
                if(!carpeta.exists())
                {
                    carpeta.mkdir();
                }
                
                Path origen= Paths.get(libro.getFoto());
                int  indice=libro.getFoto().lastIndexOf(".");
                String extension=libro.getFoto().substring(indice);
                Path destino=Paths.get("src/imagen/"+libro.getIsbn()+extension);
                Files.copy(origen, destino, StandardCopyOption.REPLACE_EXISTING);
                libro.setFoto(libro.getIsbn()+extension);
                
            }
            libros.add(libro);
        } else {
            throw new Exception("El isbn ya existe");
        }
    }

    private Libro buscarLibroPorISBN(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equalsIgnoreCase(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public List<Venta> obtenerVentasPorISBN(String isbn) {
        List<Venta> ventasFiltradas = new ArrayList<>();
        for (Venta venta : ventas) {
            for (LibroVendido libroVendido : venta.getLibrosVendidos()) {
                if (libroVendido.getLibro().getIsbn().equalsIgnoreCase(isbn)) {
                    ventasFiltradas.add(venta);
                    break; // Salimos del bucle porque ya encontramos el libro en esta venta
                }
            }
        }
        return ventasFiltradas;
    }

    
    public void guardar() throws IOException
    {
        PersistenciaSistema.guardar(this);
    }
    
    public Sistema recuperar() 
    {
        try {
            return PersistenciaSistema.recuperar();
        } catch (Exception ex) {
            return new Sistema();
        }
    }

    public List<Venta> getVentas() {
        return ventas;
    }

    public void setVentas(List<Venta> ventas) {
        this.ventas = ventas;
    }
    
    public String agregar(Venta venta) throws Exception {
        String error = "";
        for (int i = 0; i < venta.getLibrosVendidos().size(); i++) {
            LibroVendido libroVendido = venta.getLibrosVendidos().get(i);
            Libro libro = libroVendido.getLibro();
            if (libro.getStock() >= libroVendido.getEjemplas()) {
                libro.setStock(libro.getStock() - libroVendido.getEjemplas());
            } else {
                if (libro.getStock() == 0) {
                    venta.getLibrosVendidos().remove(libroVendido);
                    error = error + libro.getTitulo() + " fue eliminado por falta stock";
                } else {
                    libroVendido.setEjemplas(libro.getStock());

                    error = error + libro.getTitulo() + " se puede vender hasta " + libro.getStock() + " libros";
                    libro.setStock(0);
                }
            }
        }

        if (venta.getLibrosVendidos().isEmpty()) {
           throw new Exception("Eliminado la compra por falta de stock");
        } else {
            ventas.add(venta);
            if (!error.isEmpty()) {
                return error;
            } else {
                return "Se registro correctamente";
            }
        }
    }
    
    public void anular(int numeroFactura) throws Exception
    {
        Venta venta=buscarVenta(numeroFactura);
        if(venta==null)
        {
            throw new Exception("No existe el numero de factura");
        }
        else{
            venta.anular();
            ventas.remove(venta);
            
        }
        
    }

    public Venta buscarVenta(int numeroFactura) {
        for (Venta venta : ventas) {
            if (venta.getNumeroFactura()==numeroFactura) {
                return venta;
            }
        }
        return null; // No se encontró el libro
    }

    public List<Libro> listadoLibros(String genero, String titulo, String autor) {
        List<Libro>retornar=new ArrayList<>();
        for(Libro libro:libros)
        {
            if((!genero.isBlank()&& libro.getGenero().getNombre().toUpperCase().contains(genero.toUpperCase())))
                retornar.add(libro);
            else
                 if((!titulo.isBlank()&& libro.getTitulo().toUpperCase().contains(titulo.toUpperCase())))
                    retornar.add(libro);
                 else
                      if((!autor.isBlank()&& libro.getAutor().getNombre().toUpperCase().contains(autor)))
                        retornar.add(libro);
            
        }
        return retornar;
    }

    public ArrayList<Venta> listadoVentas(String isbn) {
       ArrayList<Venta>retornar=new ArrayList<>();
       for(Venta venta:ventas)
       {
          LibroVendido libroVendido=venta.buscarLibro(isbn);
          if(libroVendido!=null)
          {
              retornar.add(venta);
          }
       }
       return retornar;
    }

    public void exportar(String isbn) throws IOException {
        ArrayList<Venta>lista=listadoVentas(isbn);
        Exportar.exportar(lista, isbn);
    }
}



