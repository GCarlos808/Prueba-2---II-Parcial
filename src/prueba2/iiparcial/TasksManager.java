package prueba2.iiparcial;

import java.util.ArrayList;

public class TasksManager {

    private static class Tarea {
        
        private String nombre;
        private boolean completado;
        
        public Tarea(String nombre){
            this.nombre = nombre;
            this.completado = false;
        }
        
        public String getNombre(){
            return nombre;
        }
        
        public boolean isCompletado(){
            return completado;
        }
        
        public void setCompletado(boolean completado){
             this.completado = completado;
        }
    }
    
    private ArrayList<Tarea> listaDeTareas;
    
    public TasksManager(){
        this.listaDeTareas = new ArrayList<>();
    }
    
    public void agregarTarea(String nombre) {
        
        if (nombre != null && !nombre.trim().isEmpty()) {
            listaDeTareas.add(new Tarea(nombre));
        } else {
            System.out.println("El nombre de la tarea no puede estar vacio");
        }
    }
    
    public void mostrarTareas(){
        if (listaDeTareas.isEmpty()){
            System.out.println("La lista de Tareas está vacia");
            return;
        }
        
        for (int i = 0; i < listaDeTareas.size(); i++) {
            Tarea tarea = listaDeTareas.get(i);
            
            String estado = tarea.isCompletado() ? "[✓]" : "[ ]";
            System.out.println((i + 1) + ". " + estado + " " + tarea.getNombre());
        }
    }
    
    public void completarTarea(int index) {
        
        if (index >= 0 && index < listaDeTareas.size()) {
            Tarea tarea = listaDeTareas.get(index);
            
            tarea.setCompletado(true);
            System.out.println("\nTarea No. " + (index + 1) + " completada: " + tarea.getNombre());
        } else {
            System.out.println("Numero de tarea no valido. No se logro completar");
        }
    } 
}
