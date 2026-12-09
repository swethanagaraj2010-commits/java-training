import java.util.Scanner;
public class practice8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your number:");
        int number=sc.nextInt();
        String number=(number%2==0)?"even":"odd";
        System.out.println(number);
        sc.close();


    }
    
}
