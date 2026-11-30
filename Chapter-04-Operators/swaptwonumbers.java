import java.util.Scanner;
class swaptwonumbers{
    public static void main(String [] args){

        Scanner sc = new Scanner(System.in);
    System.out.print("Enter the value of a and b : ");
    int a = sc.nextInt();
    int b = sc.nextInt();
    int c = a;
    a = b;
    b = c;
    IO.println(a);
    IO.println(b);
    sc.close();


    }
}