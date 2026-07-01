
package segundoparcial325;

import java.util.Scanner;


public class Main {

    
    public static void main(String[] args) {
        
         Biblioteca biblioteca = new Biblioteca();
         
       
        Scanner sc = new Scanner(System.in);
        int opcion;
 
        do {
           
            System.out.println("\n===== Sistema de Biblioteca =====\n");
            System.out.println("1. Registrar nuevo socio");
            System.out.println("2. Registrar nuevo libro");
            System.out.println("3. Mostrar socios registrados");
            System.out.println("4. Mostrar libros disponibles");
            System.out.println("5. Buscar Libro por ID");
            System.out.println("6. Registrar Prestamo");
            System.out.println("7. Registrar devolucion");
            System.out.println("8. Mostrar prestamos activos");
            System.out.println("9. Generar informe institucional");
            System.out.println("0. Guardar y Salir");
            System.out.println("==============================\n");
 
           
            System.out.println("Seleccione una opcion: ");
            while (!sc.hasNextInt()) {
                System.out.println("Opcion invalida. Ingrese un numero.");
                sc.hasNext(); 
            }
            opcion = sc.nextInt();
 
            switch (opcion) {
 
                case 1: {
                    System.out.println("Email: ");
                    String email = sc.next();
                    System.out.println("Nombre:");
                    String nombre = sc.next();
                    System.out.println("Apellido: ");
                    String apellido = sc.next();
                    System.out.println("Dni: ");
                    int dni = sc.nextInt();
                    
                    Socio socio = new Socio(email, nombre, apellido, dni);
                    biblioteca.agregarSocio(socio);
                    break;
                }
 
                case 2: {
                    System.out.println("Codigo: ");
                    int codigo = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Titulo: ");
                    String titulo = sc.nextLine();
                    System.out.println("Autor: ");
                    String autor = sc.nextLine();
                    System.out.println("Año de publicacion");
                    int anioP = sc.nextInt();
                    System.out.println("Esta disponible: (1) SI | (2) NO");
                    int disp = sc.nextInt();
                    boolean disponible = (disp == 1);
                    
                    Libro libro = new Libro(codigo, titulo, autor, anioP, disponible);
                    biblioteca.registrarlibro(libro);
                    break;
                }
 
                case 3: {
                    biblioteca.listarSocios();
                    break;
                }
 
                case 4: {
                    biblioteca.listarLibros();
                    break;
                }
 
                case 5: {
                    System.out.println("Ingrese el ID del libro a buscar.");
                    int codigo = sc.nextInt();
                    biblioteca.buscarLibro(codigo);
                    break;
                }
 
                case 6: {
                    System.out.println("Codigo del libro: ");
                    int codigoL = sc.nextInt();
                    System.out.println("DNI del socio: ");
                    int dniS = sc.nextInt();
    
                    Libro libroP = new Libro(codigoL, "", "", 0, false);
                    Socio socioP = new Socio("", "", "", dniS);
    
                    Libro libroEncontrado = biblioteca.buscarLibro(codigoL);
                    Socio socioEncontrado = biblioteca.buscarSocio(dniS);
    
                    if (libroEncontrado != null && socioEncontrado != null) {
                    biblioteca.registarPrestamo(libroEncontrado, socioEncontrado);
                    } else {
                        System.out.println("Libro o socio no encontrado.");
                    } 
                    break;
                }
                
                case 7: {
                    System.out.println("Id del prestamo a devolver");
                    int prestamo = sc.nextInt();
                    biblioteca.registrarDevolucion(prestamo);
                    break;
                }
                
                case 8: {
                    biblioteca.listarPrestamosActivos();
                    break;
                }
                
                case 9: {
                    ArchivoUtil.exportarReporte(biblioteca.getPrestamos(), "Reporte_prestamos.txt");
                    break;
                }
                
                case 0:{
                   
                    biblioteca.guardarDatos("libros.dat", "socios.dat", "prestamos.dat");
                    System.out.println("Saliendo del sistema...");
                    break;
                }
 
                default:
                    System.out.println("Opcion invalida. Reingrese.");
                    break;
            }
 
        } while (opcion != 0);
 
        sc.close(); 
        
    }
}
    
  
        
        
        
        
        
        
        
        
        
        
        
        
    }
    
}

