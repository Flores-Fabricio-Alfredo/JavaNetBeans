package ejerciciod_operadores;

import java.util.Scanner;

public class EjercicioD_Operadores {

  
    public static void main(String[] args) {
         //declaracion de variables
        Scanner teclado = new Scanner (System.in);
        int op;
        double num1,num2,suma,resta,multiplicacion,division;
        
        System.out.println("Ingrese el primer numero a operar");
        num1 = teclado.nextInt();
        //num1 = teclado.nextDouble(); //para numeros con comas 
        System.out.println("Ingrese el segundo numero a operar");
        num2 = teclado.nextInt();
        //num2 = teclado.nextDouble(); 
        
        // Opciones5
        System.out.println("Eliga una opcion:");
        System.out.println("1. suma 2. resta 3. multiplicacion 4.division");
        op = teclado.nextInt();
        
        // Operaciones
        suma = num1 + num2;
        resta = num1 - num2;
        multiplicacion = num1 * num2;
        division = num1 / num2;
        
        // Resultados
        if (op == 1){
            System.out.printf("El resultado de la suma es: %.0f%n ",suma);
        }
        if(op == 2){
            System.out.printf("El resultado de la resta es: %.0f%n" ,resta);
        }
        if(op == 3){
            System.out.printf("El resultado de la multipicacion es: %.0f%n" ,multiplicacion);
        }
        if(op == 4){
            if(num2 > 0){
                System.out.printf("El resultado de la division es: %.2f%n" ,division);
            }
            else{
                if (num2 == 0){
                    System.out.println("El Operador no puede ser 0");
                }
                else{
                    System.out.println("El Operador no puede ser menor a 0");
                }
            }
        }
        /*Nota: 
            %.0f significa "mostrar un número flotante con cero decimales". 
            %n hace el salto de línea.
        */
    }
    
}
