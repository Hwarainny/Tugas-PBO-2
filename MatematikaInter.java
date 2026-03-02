/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
interface BedahSoal {
    int pertambahan(int a, int b);
    int pengurangan(int a, int b);
    int perkalian(int a, int b);
    int pembagian(int a, int b);
}

class Matematika implements BedahSoal{
    public int pertambahan(int a, int b){
        return a + b;
    }
    public int pengurangan(int a, int b){
        return a - b;
    }
    public int perkalian(int a, int b){
        return a * b;
    }
    public int pembagian(int a, int b){
        return a / b;
    }
}

public class MatematikaInter{
    public static void main(String[] args){
        BedahSoal mtk = new Matematika();
        
        System.out.println("Pertambahan : 20 + 10 = " + mtk.pertambahan(20,10));
        System.out.println("Pengurangan : 10 - 5 = " + mtk.pengurangan(10,5));
        System.out.println("Perkalian   : 10 * 3 = " + mtk.perkalian(10,3));
        System.out.println("Pembagian   : 20 / 2 = " + mtk.pembagian(20,2));
    }
}