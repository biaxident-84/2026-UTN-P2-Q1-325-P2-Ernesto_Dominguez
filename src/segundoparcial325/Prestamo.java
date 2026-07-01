
package segundoparcial325;

import java.time.LocalDate;


public class Prestamo {
    private int idPrestamo;
    private Libro libro;
    private Socio socio;
    private LocalDate fechaPrestamo;
    private LocalDate fechaDevolucion;
    private boolean activo;

    public Prestamo(int idPrestamo, Libro libro, Socio socio, LocalDate fechaPrestamo, LocalDate fechaDevolucion, boolean activo) {
        this.idPrestamo = idPrestamo;
        this.libro = libro;
        this.socio = socio;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
        this.activo = activo;
    }

    public int getIdPrestamo() {
        return idPrestamo;
    }

    public Libro getLibro() {
        return libro;
    }

    public Socio getSocio() {
        return socio;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaDevolucion() {
        return fechaDevolucion;
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    

    
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Prestamo) {
            Prestamo p = (Prestamo) obj;
            return idPrestamo == p.getIdPrestamo();
        }
        return false;
    }

    
    @Override
    public String toString() {
        return "\nPrestamo\n" 
                + "| idPrestamo=" + idPrestamo 
                + "| libro=" + libro 
                + "| socio=" + socio 
                + "| fechaPrestamo=" + fechaPrestamo 
                + "| fechaDevolucion=" + fechaDevolucion 
                + "| activo=" + activo;
    }
    
    
}
