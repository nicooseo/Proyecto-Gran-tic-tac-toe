/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Persistencia;

import Dominio.Sistema;
import Dominio.Venta;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 *
 * @author ignaciogutierrez
 */
public class PersistenciaSistema {
    
    public static void guardar(Sistema sistema) throws FileNotFoundException, IOException
    {
        FileOutputStream archivo=new FileOutputStream("sistema.bin");
        ObjectOutputStream escribir=new ObjectOutputStream(archivo);
        escribir.writeObject(sistema);
        escribir.close();
        
    }
    
     public static Sistema recuperar() throws FileNotFoundException, IOException, ClassNotFoundException
    {
        FileInputStream archivo=new FileInputStream("sistema.bin");
        ObjectInputStream leer=new ObjectInputStream(archivo);
        Sistema sistema=(Sistema)leer.readObject();
        int numeroFactura=1;
        if(sistema.getVentas().size()>0)
        {
            numeroFactura=sistema.getVentas().get(sistema.getVentas().size()-1).getNumeroFactura()+1;
        }
        Venta.setUltimoNroFactura(numeroFactura);
        leer.close();
        return sistema;
    }
}
