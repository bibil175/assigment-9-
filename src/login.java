import java.util.Scanner;

public class login {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String correctPassword = "admin";
        String pass;
        int attempts = 0; 

        while (attempts < 3 ) {
            System.out.print("Enter password: ");
            pass = input.nextLine();

                if (pass.equals(correctPassword)) {
                    System.out.println("Login Successful!");
                    input.close();
                    return; // keluar program 
                } else {
                    System.out.println("Wrong password!");
                    attempts++;
                } 
        }
        System.out.println("Account Locked!");

        input.close();
    }
}
