/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
class Matematika {
    int pertambahan( int a, int b){
        return a + b;
    }
    int pengurangan( int a, int b){
        return a - b;
    }
    int perkalian( int a, int b){
        return a * b;
    }
    int pembagian(int a, int b){
        return a / b;
    }
}

public class MatematikaBeraksi {
    public static void main(String[] args){
        Matematika MTK = new Matematika();
        
        System.out.println("Pertambahan : 20 + 10 = " + MTK.pertambahan(20,10));
        System.out.println("Pengurangan : 10 - 5 = " + MTK.pengurangan(10,5));
        System.out.println("Perkalian   : 10 * 3 = " + MTK.perkalian(10,3));
        System.out.println("Pembagian   : 20 / 2 = " + MTK.pembagian(20,2));
    }
}
