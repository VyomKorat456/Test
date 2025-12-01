package p1;

import java.util.Scanner;

public class BankAccount {
        int money = 1000;
        int deposit (int i){
            if(i<0){
                System.out.println("please deposit valid money ");
            }
            int value = money + i;
            System.out.println("deposit success "+value);
            return value;
        }
        int withdraw(int i) throws InsufficientBalance{
            if(i>money){
                throw new InsufficientBalance("balance is insufficient ");
            }
            int value = money-i;
            System.out.println("withdrew success "+i);
            return value;
        }
        void checkBalance(){
            System.out.println("Your Balance is " + money);
        }

    public static void main(String[] args) {
        BankAccount b1 = new BankAccount();
        Scanner scanner = new Scanner(System.in);
        System.out.println("you balance is ");
        b1.checkBalance();
        System.out.println("enter the deposit. ");
        int deposit1 = scanner.nextInt();
        b1.deposit(deposit1);
        System.out.println("enter the withdraw amount ");
        int withdraw1 = scanner.nextInt();
        b1.withdraw(withdraw1);
    }
}
