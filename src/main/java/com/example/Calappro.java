package com.example;

import java.util.Scanner;
import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;

public class Calappro{
    private static Scanner s=new Scanner(System.in);

    public static void main(String args[]){
        boolean continuar=true;

        while(continuar){
            try{
                System.out.println("CALCULADORA PRO");
                System.out.println("1. Operaciones manuales");
                System.out.println("2. Modo avanzado (Expresiones)");
                System.out.println("3. Salir");
                System.out.println("Selecciones una opcion");

                int modo=s.nextInt();
                s.nextLine();

                switch (modo) {
                    case 1: menubasico();
                        
                        break;
                
                    case 2: modoavanzado();
                    
                        break;

                    case 3: 
                        continuar=false;
                        System.out.println("Saliendo....");
                        break;

                    default: System.out.println("Opcion Invalida");
                        break;
                }
            } catch(Exception e){
                System.out.println("Error: entrada no valida");
                s.nextLine();
            }
        }
    }

    private static void menubasico(){
        System.out.println("Modo manual");
        System.out.println("A. Suma  B. Resta  C. Multi  D. Div  E. Potencia  F. Raiz");
        System.out.println("Operacion: ");
        String op=s.nextLine().toUpperCase().trim();

        System.out.println("Numero 1: ");
        Double n1=s.nextDouble();

        Double n2=0.0;
        if(!op.equals("F")){ 
            System.out.println("Numero 2: ");
        n2=s.nextDouble();
        }
        s.nextLine();

        System.out.println(">>>Resultado: <<<");
        switch (op){
            case "A":
            case "SUMA": System.out.println(n1 + n2); break;
            case "B": 
            case "RESTA": System.out.println(n1 - n2); break;
            case "C":
            case "MULTIPLICACION": System.out.println(n1 * n2); break;
            case "D":
            case "DIVISION":
                if (n2!=0) System.out.println(n1 / n2);
                 else 
                    System.out.println("Error, divie entre 0"); break;
            case "E":
            case "POTENCIA": System.out.println(Math.pow(n1, n2)); break;
            case "F":
            case "RAIZ":
                if (n1>=0) System.out.println(Math.sqrt(n1));
                else System.out.println("Error, su raiz es negativa"); break;    
        }
    } 

    private static void modoavanzado(){
 
        try{
            System.out.println("===Modo Avanzado===");
            System.out.println("Escriba su expresion completa: ");
            String expre=s.nextLine();

            Expression e=new ExpressionBuilder(expre).build();
            Double resultado=e.evaluate();

            System.out.println(">>>RESULTADO= "+resultado);
        } catch (Exception e) {
            System.out.println("ERROR EN LA EXPRESION, INGRESE NUEVAMENTE");
        }
    }

}
