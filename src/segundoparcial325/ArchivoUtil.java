
package segundoparcial325;

import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.List;


public class ArchivoUtil {
    
     public static void guardar(Object obj, String path) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path));
            oos.writeObject(obj);
            oos.close();
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    public static Object cargar(String path) {
        try {
            ObjectInputStream ois = new ObjectInputStream(new FileInputStream(path));
            Object obj = ois.readObject();
            ois.close();
            return obj;
        } catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return null;        
    }
    
    public static void exportarReporte(List<Prestamo> prestamos, String path) {
        try {
            FileWriter fw = new FileWriter(path);
            BufferedWriter bw = new BufferedWriter(fw);
            bw.write("===== Reporte de prestamos Activos =====\n");
            for (Prestamo p : prestamos) {
                if (p.isActivo()) {
                    bw.write("Fecha prestamo: " + p.getFechaPrestamo() + "\n");
                    bw.write("ID: " + p.getIdPrestamo() + "\n");
                    bw.write("Cantidad de socios: " + p.getSocio() + "\n");
                    bw.write("Cantidad de libros: " + p.getLibro() + "\n");
                    bw.write("Cantidad de prestamos: " + p.getFechaPrestamo().lengthOfYear()   + "\n");
                    bw.write("Estado: Activo\n");
                    bw.write("-------------------------------------------------\n");
                }
            }
            bw.close();
            System.out.println("Reporte exportado exitosamente.");
        }catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        
        
        
    }
    
    
    
    
    
    
    
    
}
