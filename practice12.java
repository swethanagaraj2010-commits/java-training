import java.util.Scanner;
public class practice12 {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int choice;
        do { 
            System.out.println("--menu--");
            System.out.println("1.Home");
            System.out.println("2.profile");
            System.out.println("Settings");
            System.out.println("Exit");
            choice=sc.nextInt();
        } while (choice!=0);
        System.out.println("Program Exited");
        sc.close();
    }
    
}
