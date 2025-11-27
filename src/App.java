import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in); 
        
        System.out.print("masukan total pembanyaran :");
        double totalpayment = input.nextDouble();

        System.out.print("masukan uang yang dibayar :");
        double money = input.nextDouble();

        double exchange = money - totalpayment;

        System.out.println("kembalian :" + exchange);

     input.close();


    }
}
