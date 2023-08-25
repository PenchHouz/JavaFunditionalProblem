package comp1110.lab5;

import java.util.Scanner;

public class HeadsOrTails {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Dice coins = new Dice(0,1);
        do{
            String a = sc.nextLine();
            if(a==""){break;}
            int b=-1;
            if(!a.equals("t") && !a.equals("h")){
                System.out.println("Unexpected input");
                continue;
            }else if(a=="h"){
                b=1;
            }else{
                b=0;
            }
            if(coins.rollDice()==b){
                System.out.println("Good guess!");
            }else{
                System.out.println("Bad luck!");
            }
        }while(true);
    }
}
