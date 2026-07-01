
package segundoparcial325;

import java.io.Serializable;


public class Libro implements Serializable {
    private int codigo;
    private String titulo;
    private String autor;
    private int anioPublicacion;
    private boolean disponible;

    public Libro(int codigo, String titulo, String autor, int anioPublicacion, boolean disponible) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anioPublicacion = anioPublicacion;
        this.disponible = disponible;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getAutor() {
        return autor;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }
    
    
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Libro) {
            Libro l = (Libro) obj;
            return codigo == l.getCodigo();
        } 
        return false;
    }
    
    @Override
    public String toString() {
        return "\n=== Libro ====\n" 
                + "codigo=" + codigo 
                + ", titulo=" + titulo 
                + ", autor=" + autor 
                + ", anio=" + anioPublicacion
                + ", disponible=" + disponible ;
    }
         
}
