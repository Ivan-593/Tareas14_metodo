package tareas14;

public class Tareas14 {
    
    public static double promedio (double n1, double n2, double n3){
        return (n1 + n2 + n3) / 3;
    }
    
    public static void main(String[] args) {
        
        double calculo = promedio (8.5, 7.9, 9.5);
        System.out.println("Su nota promedio es: " + calculo);
     } 
}