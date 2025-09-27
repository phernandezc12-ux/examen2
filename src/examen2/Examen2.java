/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examen2;

import java.util.Scanner;

/**
 *
 * @author Xxped
 */
public class Examen2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    Scanner sc=new Scanner(System.in);
        int opc;
        do{
        System.out.println("+++++++++++++Programa Calculadora de Matrices+++++++++++++++");
        System.out.println("1. (2a)+(3b)");
        System.out.println("2. a-b");
        System.out.println("3. (4a)-(3b)");
        System.out.println("4. Salir");
        opc=sc.nextInt();
        switch (opc) {
                case 1 ->  {
                    System.out.println("(2a)+(3b)");
                    opcion1();
                }
                case 2 ->  {
                    System.out.println("a-b");
                    opcion2();
                }
                case 3 ->  {
                    System.out.println("(4a)-(3b)");
                }
                case 4 ->  {
                }
                default -> {
                    System.out.println("Revisar la opcion");
                }
        }
        }while(opc!=4);
    }  
    public static void opcion1(){
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[2][3];
        int [][]B=new int[2][3];   
        int i,j;
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<2;i++){
            for(j=0;j<3;j++){
             System.out.println("| " + ((2 * A[i][j]) + (3 * B[i][j])) + " |");
            }
            System.out.println();
        }
}
    public static void opcion2(){
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[3][2];
        int [][]B=new int[3][2];
        int [][]R=new int[3][2];   
        int i,j;
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz B");
        for(i=0;i<2;i++){
            for(j=0;j<3;j++){
                B[i][j]=sc.nextInt();
            }
        }
        System.out.println("++++++++++++++++++++++++++++");
        for(i=0;i<3;i++){
            for(j=0;j<2;j++){
               System.out.println("| " + ((A[i][j]) + (B[i][j])) + " |");
            }
            System.out.println();
        }
}
    public static void opcion3(){
        Scanner sc=new Scanner(System.in);
        int [][]A=new int[3][2];
        int [][]B=new int[3][2];  
        int i,j;
        System.out.println("Ingrese valores del Matriz A");
        for(i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=sc.nextInt();
            }
        }
        System.out.println("Ingrese valores del Matriz B");
        for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    B[i][j] = sc.nextInt();
            }
         }
            System.out.println("OPERANDO...");
            System.out.println("El resultado es: ");
            for (i = 0; i < 2; i++) {
                for (j = 0; j < 3; j++) {
                    System.out.println("| " + ((4 * A[i][j]) - (3 * B[i][j])) + " |");
                }
            }
        }
    }
    
         