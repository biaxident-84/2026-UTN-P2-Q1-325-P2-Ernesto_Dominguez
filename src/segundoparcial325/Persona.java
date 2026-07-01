
package segundoparcial325;


public abstract  class Persona {
    private String nombre;
    private String apellido;
    private int dni;

    public Persona(String nombre, String apellido, int dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getDni() {
        return dni;
    }
    
     @Override
    public boolean equals(Object obj) {
        if (obj instanceof Persona) {
            Persona p = (Persona) obj;
            return dni == p.getDni();
        }
        return false;
    }


    @Override
    public String toString() {
        return "Persona{" + "nombre=" + nombre + ", apellido=" + apellido + ", dni=" + dni + '}';
    }
    
    

  
    
}
