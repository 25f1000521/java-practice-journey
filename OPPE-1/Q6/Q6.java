// WAP to find the sum of digits of a number

import java.util.Scanner;

class Q6{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter you number: ");
        String num = sc.nextLine();

        int sum = 0;

        for ( int i = num.length() - 1; i >= 0; i--){
            sum = sum + (num.charAt(i) - '0'); 
        }
        System.out.println(sum);
    }
}