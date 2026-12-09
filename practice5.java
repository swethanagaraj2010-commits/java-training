import java.util.Scanner;
public class practice5 {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 no:");
        int a=sc.nextInt();
        System.out.println("Enter 2 no:");
        int b=sc.nextInt();
        System.out.println("Entere 3 no:");
        int c=sc.nextInt();
    if(a>b && a>c){
        System.out.println("a is largest");
    }
    else if(b>a && b>c){
        System.out.println("b is largest");
    }
    else{
        System.out.println("c is largest");
    }
    sc.close();
}
}