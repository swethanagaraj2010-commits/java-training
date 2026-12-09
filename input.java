import java.util.Scanner;
public class input {
    public static void main (String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your name:");
        String name=sc.nextLine();
        System.out.print("enter your age:");
        int age=sc.nextInt();
        System.out.print("enter your marks:");
        double marks=sc.nextDouble();
        System.out.println(name);
        System.out.println(age);
        System.out.println(marks);
        sc.close();
    }
}
