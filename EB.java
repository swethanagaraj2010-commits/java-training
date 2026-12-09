import java.util.Scanner;
public class EB {
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter unit:");
        int unit=sc.nextInt();
        double bill;
        if(unit<0){
            System.out.println("Invalid unit:");
        }else if(unit<=100){
            bill=unit*1.5;
            System.out.println("Your bill is:"+bill);
        }else if(unit<=200){
            bill=unit*2.5;
            System.out.println("Your bill is:"+bill);
        }else if(unit<=300){
            bill=unit*4;
            System.out.println("Your bill is:"+bill);
        }else{
            bill=unit*5;
            System.out.println("Your bill is:"+bill);
        }
        sc.close();

    }
}
