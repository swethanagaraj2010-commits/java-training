import java.util.Scanner;
public class favthigs {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter you fav food:");
        String food =sc.nextLine();
        System.out.println("Enter your fav colour:");
        String colour=sc.nextLine();
        System.out.println("Enter your fav number:");
        int number=sc.nextInt();
        System.out.println("Enter your CGPA:");
        double CGPA=sc.nextDouble();
        System.out.println(food);
        System.out.println(colour);
        System.out.println(number);
        System.out.println(CGPA);
        sc.close();

    }
}
