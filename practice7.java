import java.util.Scanner;
public class practice7 {
    public static void main(String[]args){
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter your amount:");
        int amount=sc.nextInt();
        System.out.println("Enter your membership type:");
        String membership=sc.nextLine();
        if(amount>=5000){
            System.out.println("yes");
            if(membership.equals("premium")){
                System.out.println(amount*20/100);
            }if(membership.equals("regular")){
                System.out.println(amount*10/100);
            }
        }else if(2000<=amount&&amount<5000){
            System.out.println(amount*5/100);
        }else{
            System.out.println("no discount");
        }
        sc.close();
    }
}
