// WAP to check whether if a year is a leap year or not . Print Leap year or Not Leap year.

import java.util.Scanner;

class Q8{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter year: ");
        int year = sc.nextInt();

        if ( year % 400 == 0 || ( year % 4 == 0 && year % 100 != 0)){
            System.out.println("Leap Year !");
        } else{
            System.out.print("Not Leap year !");
        }
    }
}