/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Lenovo
 */
class SingSong {
    public SingSong(){
        String[] nama = {"B", "I", "N", "G", "O"};
        
        for(int i = 0; i <= 5; i++){
            System.out.println("There was a farmer who had a dog");
            System.out.println("And Bingo was his name-O!");
            
            for(int j = 0; j < 3; j++){
                for(int k = 0; k < 5; k++){
                    if(k < i){
                        System.out.print("(clap)");
                    }
                    else{
                        System.out.print(nama[k]);
                    }
                    
                    if(k < 4){
                        System.out.print("-");
                    }
                }
                System.out.println();
            }
            System.out.println("And Bingo was his name-O");
            System.out.println();
        }
    }   
}

public class Bingo{
    public static void main(String[] args){
        new SingSong();
    }
}


