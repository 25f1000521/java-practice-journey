// WAP to print multiplication table of N up to 10, separated by spaces.

import java.util.Scanner;

class Q7{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter value of n: ");
        int n = sc.nextInt();
        String table = "";

        for ( int i = 1; i <= 10; i++){
            table = table + " " + (n*i);
        }
        System.out.println(table);
    }
}