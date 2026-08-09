package ejercicioc_merseria;

import java.util.Scanner;

public class EjercicioC_Merseria {

 
    public static void main(String[] args) {
       // Merceria mayoriata -> vende al por mayor
        // Menos de 5 paquetes NO VENDE
        // Entre 5 y 15 sale 10 USD el envio
        // Mas de 15 el envio es gratis

        double montoTotal, diferencia, descuento, totalConDesc;
        int cantidadPaquetes;
        Scanner teclado = new Scanner(System.in);

        // preguntar cuantos paquete son ? 
        System.out.println("Ingresela cantidad de paquetes");
        cantidadPaquetes = teclado.nextInt();

        // evaluar los posibles casos
        if (cantidadPaquetes < 5) {
            if (cantidadPaquetes < 0) {
                System.out.println("No se permiten compras con cantidad de paquetes negativos");
            } else {
                System.out.println("No se permite venta minorista (catidad de paquetes nemor a 5)");
            }
        } else {

            System.out.println("Ingrese el monto total de la compra");
            // Reinicio el teclado 
            teclado = new Scanner(System.in);
            montoTotal = teclado.nextDouble();

            if (cantidadPaquetes >= 5 && cantidadPaquetes <= 15) {
                System.out.println("El costo del envio es de 10 USD");
                montoTotal = montoTotal + 10;
            } else {
                System.out.println("El envio es gratis (envio mayor o igual a 15)");
                System.out.println("Gracias por su compra");
            }
            if (montoTotal < 100) {
                diferencia = 100 - montoTotal;
                System.out.println("El monto es menor a 100 por lo que no posee promocion."
                        + "Necesita comprar." + diferencia + " USD para entrar en promo");
            } else {
                if (montoTotal >= 100 && montoTotal <= 300) {
                    descuento = montoTotal * 0.05;
                    totalConDesc = montoTotal - descuento;
                    System.out.println("Por su compra tiene un descuento del 5%. que equivale a: " + descuento
                            + " El monto Total con descuento es de: " + totalConDesc);
                } else {
                    descuento = montoTotal * 0.10;
                    totalConDesc = montoTotal - descuento;
                    System.out.println("Por su compra tiene un descuento del 10%. que equivale a: " + descuento
                            + " El monto Total con descuento es de: " + totalConDesc);
                }
            }

        }
 
    }
    
}
