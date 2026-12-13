// WAP that reads an integer & prints "Even" if it is even & "Odd" if it is odd.

import java.util.Scanner;

class Q3{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your number: ");
        int num = sc.nextInt();

        if ( num < 0){
            System.out.println("Negative Number");
        }else if ( num % 2 == 0){
            System.out.println("Even");
        }else {
            System.out.println("Odd");
        }
    }
}