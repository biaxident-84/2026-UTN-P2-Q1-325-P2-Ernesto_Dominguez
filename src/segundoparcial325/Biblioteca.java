
package segundoparcial325;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


public class Biblioteca {
    private Repositorio<Libro> repoLibros = new Repositorio<>();
    private Repositorio<Socio> repoSocios = new Repositorio<>();
    private Repositorio<Prestamo> repoPrestamos = new Repositorio<>();
   
    
    public void registrarlibro(Libro l) {
        repoLibros.agregar(l);
    }
    
      
    public void listarLibros() {
        for (Libro l : repoLibros.listar()) {
            System.out.println(l.toString());
        }
    }
    
    public Libro buscarLibro(int codigo) {
        Libro libroABuscar = new Libro(codigo, "", "", 0, false);
        Libro encontrado = repoLibros.buscar(libroABuscar);
        if (encontrado != null) {
            System.out.println("Libro encontrado: " + encontrado.toString());
            return encontrado;
        } else {
            System.out.println("Libro no encontrado.");
        }
        return null;
    }
    
    public void agregarSocio(Socio s) {
        repoSocios.agregar(s);
    }
    
    public void listarSocios() {
        for (Socio s : repoSocios.listar()) {
            System.out.println(s.toString());
        }
    }
    
    public boolean registarPrestamo(Libro l, Socio s) {
        if (!l.isDisponible()){
            System.out.println("El libro no esta disponible.");
            return false;
        }
        int id = repoPrestamos.listar().size() + 1;  
        LocalDate fechaPrestamo = LocalDate.now();
        LocalDate fechaDevolucion = fechaPrestamo.plusDays(7); // 7 dias para devolver
        
        Prestamo prestamo = new Prestamo(id, l, s, fechaPrestamo, fechaDevolucion, true);
        repoPrestamos.agregar(prestamo);
        l.setDisponible(false);
        
        System.out.println("Prestamo realizado exitosamente.");
        return true;
    }
    
    public boolean registrarDevolucion(int idPrestamo) {
        for (Prestamo p : repoPrestamos.listar()) {
            if (p.getIdPrestamo() == idPrestamo && p.isActivo()) {
                p.setActivo(false);
                p.getLibro().setDisponible(true); // El libro vuelve a estar disponible
                System.out.println("Devolucion registrada existosamente.");
                return true;
            }
        }
        System.out.println("Prestamos no encontrado o devuelto");
        return false;
    }
    
    public void listarPrestamosActivos() {
        for (Prestamo p : repoPrestamos.listar()) {
            if (p.isActivo()) {
                System.out.println(p.toString());
            }
        }
    }
    
    public void guardarDatos(String pathLibros, String pathSocios, String pathPrestamos) {
        ArchivoUtil.guardar(repoLibros.listar(), pathLibros);
        ArchivoUtil.guardar(repoSocios.listar(), pathSocios);
        ArchivoUtil.guardar(repoPrestamos.listar(), pathPrestamos);
    }
    
    public void cargarDatos(String pathLibros, String pathSocios, String pathPrestamos) {
        List<Libro> libros = (List<Libro>) ArchivoUtil.cargar(pathLibros);
        List<Socio> socios = (List<Socio>) ArchivoUtil.cargar(pathSocios);
        List<Prestamo> prestamos = (List<Prestamo>) ArchivoUtil.cargar(pathPrestamos);
        
        if (libros != null) libros.forEach(l -> repoLibros.agregar(l));
        if (socios != null) socios.forEach(s -> repoSocios.agregar(s));
        if (prestamos != null) prestamos.forEach(p -> repoPrestamos.agregar(p));
    }
    
    public List<Prestamo> getPrestamos() {
        return repoPrestamos.listar();
    }
    
    public Socio buscarSocio(int dni) {
        Socio socioABuscar = new Socio("", "", "", dni);
        Socio encontrado = repoSocios.buscar(socioABuscar);
        if (encontrado != null) {
            System.out.println("Socio encontrado: " + encontrado.toString());
            return encontrado;
        } else {
            System.out.println("Socio no encontrado.");
        }
        return null;
    }
  
    
    
    
    
    
    

}
