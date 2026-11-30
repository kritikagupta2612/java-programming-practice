import java.util.Scanner;
public class FahrenheitToCelcius {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Temperature converter");
        System.out.print("Enter your temperature in F: ");
        float fah = sc.nextFloat();
        float cel = (fah - 32) * 5 / 9 ; 
        System.out.println("You temperature is " + cel + "C");
        sc.close();

    }

    
}
