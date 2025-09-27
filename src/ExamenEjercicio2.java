
import static examen2.Examen2.opcion1;
import static examen2.Examen2.opcion2;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author Xxped
 */
public class ExamenEjercicio2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
          Scanner lector = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("+++++++++++++Programa Calculadora de Matrices+++++++++++++++");
            System.out.println("1. (5a)+(3b)");
            System.out.println("2. a+b");
            System.out.println("3. (2a)-(2b)");
            System.out.println("4. SALIR");
            opcion = lector.nextInt();
            switch (opcion) {
                case 1: {
                    System.out.println("(5a)+(3b)");
                    prim();
                    break;
                }
                case 2: {
                    System.out.println("a+b");
                    seg();
                    break;
                }
                case 3: {
                    System.out.println("(2a)-(2b)");
                    ter();
                    break;
                }
                case 4: {
                    System.out.println("Revisar la opcion");
                    break;
                }
                }
        } while (opcion != 4);
    }

    public static void prim() {
        Scanner lector = new Scanner(System.in);
        int[] vec1 = new int[3];
        int[] vec2 = new int[3];
        int[] rec = new int[3];
        int i;
        String preg;
        do {
            System.out.println("Ingrese los numeros del vector a: ");
            for (i = 0; i < 3; i++) {
                vec1[i] = lector.nextInt();
            }
            System.out.println("Ingrese los numeros del vector b: ");
            for (i = 0; i < 3; i++) {
                vec2[i] = lector.nextInt();
            }
            System.out.println("++++++++++++++++++++++++++++++++++");
            for (i = 0; i < 3; i++) {
                rec[i] = (5 * vec1[i]) + (3 * vec2[i]);
                System.out.println("| " + rec[i] + " |");
            }
            System.out.println("¿Desea seguir operando?");
            preg = lector.next().toUpperCase();
        } while (preg.equals("SI"));
    }

    public static void seg() {
        Scanner lector = new Scanner(System.in);
        int[] a = new int[3];
        int[] b = new int[3];
        int i;
        String preg;
        do {
            System.out.println("Ingrese los valores del vector a: ");
            for (i = 0; i < 3; i++) {
                a[i] = lector.nextInt();
            }
            System.out.println("Ingrese los valores del vector b: ");
            for (i = 0; i < 3; i++) {
                b[i] = lector.nextInt();
            }
            System.out.println("+++++++++++++++++++++++++++++++++++++++++++");
   
            for (i = 0; i < 3; i++) {
                System.out.println("| " + (a[i] + b[i]) + " |");
            }
            System.out.println("¿Desea seguir en esta opción?");
            preg = lector.next().toUpperCase();
        } while (preg.equals("SI"));
    }

    public static void ter() {
        Scanner lector = new Scanner(System.in);
        int[] a = new int[3];
        int[] b = new int[3];
        int i;
        String preg;
        do {
            System.out.println("Ingrese los valores del vector a: ");
            for (i = 0; i < 3; i++) {
                a[i] = lector.nextInt();
            }
            System.out.println("Ingrese los valores del vector b: ");
            for (i = 0; i < 3; i++) {
                b[i] = lector.nextInt();
            }
            System.out.println("++++++++++++++++++++++++++++++++++++++++++++++");
           
            for (i = 0; i < 3; i++) {
                System.out.println("| " + ((2*a[i]) - (2*b[i])) + " |");
            }
            System.out.println("¿Desea seguir en esta opcion?");
            preg = lector.next().toUpperCase();
        } while (preg.equals("SI"));
    }

    }
    
    
