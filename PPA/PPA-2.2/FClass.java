// Write a program to accept a string input from user and print the characters at even indices.


import java.util.*;
public class FClass{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String s1 = sc.next();
        evenDisplay(s1);
    }

    public static void evenDisplay(String s1){
        int i;
        int n = s1.length();
        String s = "";

        for (i = 0; i < n; i++){
            if ( i % 2 == 0){
                s = s + "" + s1.substring( i,i+1);
                
            }
        }
        System.out.println(s);
    }
}