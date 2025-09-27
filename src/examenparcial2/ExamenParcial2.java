/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package examenparcial2;

import java.util.Scanner;

/**
 *
 * @author Eliezer
 */
public class ExamenParcial2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int opc;
        Scanner lector=new Scanner (System.in);
        do{
        System.out.println("+++++++++Menu+++++++++++");
        System.out.println("1. (2a)+(3b)");
        System.out.println("2. a-b");
        System.out.println("3. (4a)-(3b)");
        System.out.println("4. +++++++++++++exit+++++++++++++++++++");
        opc =lector.nextInt();
        switch (opc){
            case 1:{
                opcion1();
                System.out.println("opc1");
            break;
        }
            case 2:{
                opcion2();
                System.out.println("opc2");      
              break;  
            }
            case 3:{
                opcion3();
                System.out.println("opc3");
              break;  
            }
            case 4:{
               
              break;  
            }default:{
                System.out.println("Revise Operacion ");
                break;
            }
    }
    }while (opc!=4);
    
    
    }
    public static  void opcion1(){
        int [][]B=new int [2][3];
        int [][]A=new int [2][3];
        int [][]R=new int [2][3];
        int i,j;
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                B[i][j]=lector.nextInt();
            }
        }
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                R[i][j]=(2*A[i][j])+(3*B[i][j]);
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
    }
    public static  void opcion2(){
      
        int [][]A=new int [2][3];
        int [][]R=new int [2][3];
        int [][]B=new int [2][3];
        int i,j;
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                R[i][j]=A[i][j]-B[i][j];
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
    }
    public static  void opcion3(){
        
        int [][]A=new int [2][3];
        int [][]R=new int [2][3];
        int [][]B=new int [2][3];
        int i,j;
        Scanner lector=new Scanner(System.in);
         System.out.println("Ingrese los valores de A");
        for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                A[i][j]=lector.nextInt();
            }
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                B[i][j]=lector.nextInt();
            }
        }
        
         for (i=0;i<2;i++){
            for(j=0;j<3;j++){
                R[i][j]=(4*A[i][j])-(3*B[i][j]);
                System.out.print("|"+R[i][j]+"|");
            }
             System.out.println("");
        }
    }
 
}
   
    

