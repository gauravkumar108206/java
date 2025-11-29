package Object;

import java.sql.SQLOutput;
import java.util.Scanner;

class BankAccount {
    private int accountNumber;
    private long balance=0;

    public long getBalance() {
        return balance;
    }
//
//    public void setBalance(long balance) {
//        this.balance = balance;
//    }


    public int getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(int accountNumber) {
        this.accountNumber = accountNumber;
    }


    void deposit(long amount) {
        balance += amount;
        System.out.println("Amount after deposit : " + balance);
    }

    void withdraw(long withdrawn) {
        if (withdrawn <= balance) {
            balance -= withdrawn;
            System.out.println("Amount after withdraw : " + balance);

        } else {
            System.out.println("Low balance");
        }

//        Scanner in = new Scanner(System.in);
//        System.out.print("Enter 1 for deposit or 2 for withdraw: ");
//        int n = in.nextInt();
//        if (n == 1) {
//            System.out.print("Enter money you want to deposit: ");
//            System.out.println(balance);
//        } else {
//            System.out.print("Enter money you want to withdraw: ");
//            System.out.println(balance);
//        }
    }
}


    public class Encapsulation {
        public static void main(String[] args) {
            BankAccount obj = new BankAccount();
            BankAccount obj1 = new BankAccount();
            BankAccount obj2 = new BankAccount();
            obj.deposit(2000);
            obj.withdraw(1000);
            System.out.println(obj.getBalance());


           // obj.setBalance(10000);
            obj1.setAccountNumber(1000);
            obj1.deposit(5000);
            obj1.withdraw(100);
            System.out.println(obj1.getBalance());

//            Scanner in = new Scanner(System.in);
//            System.out.print("Deposit money: ");
//            obj.deposit(in.nextLong());
//            System.out.print("Withdraw money: ");
//            obj.withdraw(in.nextLong());
//            System.out.println("Account Number: " + obj.getAccountNumber());
//            System.out.println("Account Number: " + obj1.getAccountNumber());
//            System.out.println("Account Number: " + obj2.getAccountNumber());
//            System.out.println("Your balance: " + obj.getBalance());
        }
    }

