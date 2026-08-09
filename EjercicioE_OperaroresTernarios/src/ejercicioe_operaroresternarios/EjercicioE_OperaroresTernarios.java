package ejercicioe_operaroresternarios;

import java.util.Scanner;

public class EjercicioE_OperaroresTernarios {

    
    public static void main(String[] args) {
        /* programa que dependiendo del promedio de un alumno
        nos diga si aprobo o no una materia */
        
        //declaraciones de variables
        double promedio;
        String condicionFinal;
        Scanner teclado = new Scanner (System.in);
        
        // pedirle al usuario que ingrese el promedio por teclado
        System.out.println("Ingrese el promedio del Alumno");
        promedio = teclado.nextDouble();
        
        // Operador Ternario 
        condicionFinal = promedio >= 6 ? "Aprobado" : "Desaprobado";
        
        System.out.println("La condicion final del Alumno es - " + condicionFinal + " - El promedio fue : " + promedio);
        
        
    }
    
}
