package org.example;

public class vectores {

    public static void main(String[] args){
        int numeritos [] = {3,4,5,2,1};

        int suma = 0;

        for (int i = 0; i < numeritos.length; i++ ){
            suma = suma + numeritos[i];


        }
        System.out.println("El resultado es " + suma);
    }
}
