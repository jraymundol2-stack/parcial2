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
public class Serie2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         int opc;
        Scanner lector=new Scanner (System.in);
        do{
        System.out.println("+++++++++Menu+++++++++++");
        System.out.println("1. (5a)+(3b)");
        System.out.println("2. a+b");
        System.out.println("3. (2a)-(2b)");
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
        int b []=new int [3];
        int a []=new int [3];
        int r []=new int[3];
        int i;
        Scanner lector=new Scanner(System.in);
        System.out.println("Ingrese los valores de B");
        for (i=0;i<3;i++){
                b[i]=lector.nextInt();
        }
         System.out.println("Ingrese los valores de A");
        for (i=0;i<3;i++){
                a[i]=lector.nextInt();
        }
         for (i=0;i<3;i++){
            
                r[i]=(5*a[i])+(3*b[i]);
                System.out.println("|"+r[i]+"|");
}
             System.out.println("");
        }

    
    public static  void opcion2(){
      
        int a[]=new int [3];
        int b[]=new int [3];
        int r[]=new int [3];
        int i;
        Scanner lector=new Scanner(System.in);
        
         System.out.println("Ingrese los valores de A");
        for (i=0;i<3;i++){
               a[i]=lector.nextInt();
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<3;i++){
            
                b[i]=lector.nextInt();
            
        }
        
         for (i=0;i<3;i++){
            
                r[i]=a[i]+b[i];
                System.out.println("|"+r[i]+"|");
            }
             System.out.println("");
        }
    
    public static  void opcion3(){
        
        int a[]=new int [3];
        int b[]=new int [3];
        int r[]=new int [3];
        int i;
        Scanner lector=new Scanner(System.in);
         System.out.println("Ingrese los valores de A");
        for (i=0;i<3;i++){
            
                a[i]=lector.nextInt();
            
        }
        System.out.println("Ingrese los valores de B");
        for (i=0;i<3;i++){
            
                b[i]=lector.nextInt();
            
        }
        
         for (i=0;i<3;i++){
            
                r[i]=(2*a[i])-(2*b[i]);
                System.out.println("|"+r[i]+"|");
            }
             System.out.println("");
        }
    }


    
    

