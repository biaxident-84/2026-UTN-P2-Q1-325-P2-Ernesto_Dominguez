
package segundoparcial325;


public class Socio extends Persona {
    private String email;

    public Socio(String email, String nombre, String apellido, int dni) {
        super(nombre, apellido, dni);
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + "email: " + email ;
    }

}
