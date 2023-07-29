package comp1110.lab2;

public class Countries {
    public static void main(String[] args) {
        String[] country = {"Germany","Argentina","Netherlands","Brazil"};
        for (String i : country){
            if(i != "Argentina") {
                System.out.println(i);
            }
        }

    }
}
