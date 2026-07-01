
package segundoparcial325;

import java.util.ArrayList;
import java.util.List;


public class Repositorio <T> {
    private ArrayList<T> elementos = new ArrayList<>();
    
     public void agregar(T objeto) {
        if(elementos.contains(objeto)) {
            System.out.println("No se permiten elementos duplicados.");
        } else {
            elementos.add(objeto);
            System.out.println("Elemento agregado satisfactoriamente");
        }
    }
    
    public List<T> listar() {
        return elementos;
    }
    
    public T buscar(T objeto) {
        for (T element : elementos) {
            if (element.equals(objeto))
                return element;
        }
        return null;
    }
    
    public void eliminar(T objeto) {
        if (elementos.isEmpty()) {
            System.out.println("La lista esta vacia");
        } else {
            elementos.remove(objeto);
            System.out.println("Elemento eliminado correctamente.");  
            
        }
    }
    
    
}
