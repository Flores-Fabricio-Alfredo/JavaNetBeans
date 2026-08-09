package ejerciciob_calculadora;

import java.util.Scanner;

public class EjercicioB_Calculadora {


    public static void main(String[] args) {
         Scanner teclado = new Scanner (System.in);
        int opcion;
        double num1,num2,suma,resta,multiplicacion,division;
        
        System.out.println("Calculadora");
        System.out.println("Ingrese el primer numero:");
        num1 = teclado.nextDouble();
        System.out.println("Ingrese el segundo numero:");
        num2 = teclado.nextDouble();
        
        System.out.println("Elija una opcion");
        System.out.println("1. suma \n2. resta \n3. multiplicacion \n4. division");
        opcion = teclado.nextInt();
        
        switch(opcion){
            case 1 -> {
                suma = num1 + num2;
                System.out.printf("El resultado de la suma es: %.0f%n", suma);
            }
            case 2 -> {
                resta = num1 - num2;
                System.out.printf("El resultado de la resta es: %.0f%n", resta);
            }
            case 3 -> {
                multiplicacion = num1 * num2;
                System.out.printf("El resultado de la multiplicacion es: %.0f%n", multiplicacion);
            }
            case 4 -> {
                if ( num2 == 0){
                    System.out.println("Error no puede dividir entre 0");
                }else{
                    division = num1 / num2;
                    System.out.printf("El resultado de la division es: %.2f%n", division);
                }
            }
                
            default -> System.out.println("Opcion no valida");
        }
        
    }
    
}
