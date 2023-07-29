package comp1110.lab2;

import java.util.Scanner;

public class Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int height = sc.nextInt();
        int lengths = (height*2)-1;
        boolean fir = true;
        int ls = height;
        int rs = height;
        for (int i = 0 ; i < height ; i++ ) {
            int space = height+i;
            if (fir){
                fir = false;
            }
            else if (!fir){
                ls--;
                rs++;
            }
            if (i==height-1){
                for (int k = 0 ; k < lengths ; k++ ) {
                    System.out.print("*");
                    }
                System.out.println();
                break;
            }
            for (int j = 0; j<space;j++){
                if(j==ls-1 || j==rs-1){
                    System.out.print("*");
                }
                else{
                    System.out.print("_");
                }
            }
            System.out.println();
        }
    }
}
