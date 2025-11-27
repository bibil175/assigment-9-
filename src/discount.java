import java.util.Scanner;

public class discount {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

           System.out.print("total payment : ");
            double totalPayment = input.nextDouble();
            System.out.print("money : ");
            double money = input.nextDouble();

            double discount = 0; 
            if (totalPayment> 200000) {
                discount = totalPayment * 0.20;
            } else if (totalPayment> 50000) {
                discount = totalPayment * 0.10;
            }

            double finalPayment = totalPayment - discount;
            double exchange = money - finalPayment;
        
        System.out.println("discount: " + discount);
        System.out.println("final payment: " + finalPayment);
        System.out.println("exchange: " + exchange);

        input.close();
    }
}