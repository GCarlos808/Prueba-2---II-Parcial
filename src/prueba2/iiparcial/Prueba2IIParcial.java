package prueba2.iiparcial;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Prueba2IIParcial {
    
    
    static TasksManager tm = new TasksManager();
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        int opcion = 0;
        
        do {
            System.out.println("GESTOR DE TAREAS");
            System.out.println("====================");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Mostrar tareas");
            System.out.println("3. Completar tarea");
            System.out.println("4. Salir");
            System.out.print("Selecciona una opcion: ");
            
            try {
                opcion = sc.nextInt();
                sc.nextLine();
                
                
                switch (opcion) {
                    case 1:
                        System.out.print("Ingresa la nueva tarea: ");
                        String nuevaTarea = sc.nextLine();
                        tm.agregarTarea(nuevaTarea);
                        System.out.println("✓ Tarea agregada: " + nuevaTarea);
                        break;
                        
                    case 2:
                        System.out.println("LISTA DE TAREAS");
                        System.out.println("====================");
                        tm.mostrarTareas();
                        break;
                        
                    case 3:
                        System.out.print("Número de tarea a completar: ");
                        int numeroTarea = sc.nextInt();
                        sc.nextLine();
                        
                        tm.completarTarea(numeroTarea - 1); 
                        break;
                        
                    case 4:
                        System.out.println("EXIT");
                        break;
                        
                    default:
                        System.out.println("Opcion no valida. Intenta de nuevo.");
                } 
                
            } catch (InputMismatchException e) {
                System.out.println("Por favor ingrese un numero valido.");
                sc.next();
            } catch (Exception e) {
                System.out.println("Ha ocurrido un error: " + e.getMessage());
            }
            
        } while (opcion != 4);
    }
}
