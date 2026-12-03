/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package arreglo_taller;
import java.util.Random;
import java.util.Arrays;
public class Arreglo_taller {

        public static void main(String[] args) {
            int[] numeros = new int[100];
            Random aleatorio = new Random ();
            for (int i = 0; i < numeros.length; i++){
                numeros[i] = aleatorio.nextInt(101);
            }
            hallarmayor(numeros);
            hallarmenor(numeros);
            mostrarprimos(numeros);
            mostrarpares(numeros);
            calcularpromedio(numeros);
            sumarPrimeryUltimo (numeros);     
            existe100(numeros);
            Arrays.sort(numeros);
            System.out.println("arreglo ordenado:");
            System.out.println(Arrays.toString(numeros));
        }

        public static void hallarmayor(int[] a) {
            int mayor = a[0];
            for (int i = 0; i < a.length; i++) {
                if (a[i] > mayor) {
                    mayor = a[i];
                    //hallarmayor()
                }
            }
            System.out.println("el mayor es " + mayor);
        }
    

    public static void hallarmenor(int[] a) {
        int menor;
        menor = a[0];

        for (int i = 0; i < a.length; i++) {
            if (a[i] < menor) {
                menor = a[i];

            }
        }

        System.out.println("el menor es " + menor);
    }
   public static void mostrarprimos(int [] a){
       System.out.println("numeros primos: ");
       for (int i = 0; i < a.length; i++) {
           
           int numero = a[i];
           boolean primo = true;
           
           if (numero < 2) {
               primo = false;
           }
           for (int j = 2; j < numero; j++) {
               if (numero % j == 0) {
                   primo = false;
                   break;
               }
           }
           if (primo){
               System.out.println(numero + "");
           }
               }
       System.out.println();
   }
    public static void mostrarpares (int[] a) {
        System.out.println("numeros pares:");
        for (int i = 0; i < a.length; i++) {
            if (a[i] % 2 == 0) {
                System.out.println(a[i] + "");
            }
        }
        System.out.println();
    } 
    public static void calcularpromedio (int[] a){
        int suma = 0;
        for (int i = 0; i < a.length; i++){
            suma = suma + a[i];
        }
        double promedio = (double) suma / a.length;
        System.out.println("el promedio es:" + promedio);
    }
    public static void sumarPrimeryUltimo (int[] a){
        int suma = a[0] + a[a.length - 1];
        System.out.println("la suma del primero y ultimo es" + suma);
    }
     public static void existe100 (int[] a){
         for(int i = 0; i < a.length; i++) {
             if (a[i] == 100) {
                 System.out.println("existe cien");
                 return;
             }
         }
     }     
}
