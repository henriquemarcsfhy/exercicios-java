package application;

import java.util.Locale;
import java.util.Scanner;
import util.Account;

public class signin {
    public static void main(String[] args){
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter account number: ");
        int number = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter account holder: ");
        String name = sc.nextLine();
        System.out.println("is there an initial deposit(y/n)?");
        String yesNo = sc.next();
        Account acc;

        if(yesNo.equals("y")){
            System.out.println("Enter initial deposit value: ");
            double initialDeposit = sc.nextDouble();
             acc = new Account(number,name,initialDeposit);

        } else {
             acc = new Account(number,name);
        }

        System.out.println(acc);

        System.out.println("Enter a deposit value: ");
        double deposit = sc.nextDouble();
        acc.deposit(deposit);
        System.out.println("Updated account data");
        System.out.println(acc);
        System.out.println();
        System.out.println("Enter a withdraw value: ");
        double withdraw = sc.nextDouble();
        acc.withDraw(withdraw);
        System.out.println("Updated account data");
        System.out.println(acc);










        sc.close();

    }

}