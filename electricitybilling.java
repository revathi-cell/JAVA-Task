import java.util.Scanner;
public class electricitybilling{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        String name=sc.nextLine();
        int units=sc.nextInt();
        int bill=0;
        if(units<=100){
            bill=units*2;
        } 
        else if(units<=200){
            bill=200+(units-100)*3;
        } 
        else{
            bill=200+300+(units-200)*5;
        }
        bill=bill+50;
        System.out.println("Customer Name:"+name);
        System.out.println("Units Consumed:"+units);
        System.out.println("Total Bill:"+bill);
        sc.close();
    }
}