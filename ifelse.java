import java.util.Scanner;
public class ifelse {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter your mark:");
        int mark=sc.nextInt();
        if (mark<35){
            System.out.println("fail");
        }else{
            System.out.println("pass");
        }
        sc.close();
    }
}
