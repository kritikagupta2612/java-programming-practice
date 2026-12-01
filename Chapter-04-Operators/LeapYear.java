import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Welcome to New Year calculator!!");
        System.out.print("Please enter the year you want to check");
        int year = input.nextInt();

        if(year % 400 == 0){
            System.out.println("Your year is a leap year!");
        }
        else if( year % 100 == 0 && (year % 100) != 0){
            System.out.println("Your year is a leap year!");
        } else{
            System.out.println("You year is not a leap year!!");
        }
        input.close();
    }
}
