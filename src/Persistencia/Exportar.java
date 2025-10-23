
package Persistencia;

import Dominio.LibroVendido;
import Dominio.Venta;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Exportar {
    public static void exportar(List<Venta>lista,String isbn) throws IOException
    {
        FileWriter escritor=new FileWriter("ventas.csv");
         escritor.write("Fecha;Cliente;Factura;Cantidad;Precio;Total\n");


        for(Venta venta:lista)
        {
            LibroVendido libroVendido=venta.buscarLibro(isbn);
            
            escritor.write(venta.getFecha()+";"+ venta.getNombreCliente()+";"+venta.getNumeroFactura()+";"+libroVendido.getEjemplas()+";"+ libroVendido.getEjemplas()+";"+libroVendido.getLibro().getPrecioVenta()+";"+ libroVendido.total()+"\n");


        }
        escritor.close();
    }
}
