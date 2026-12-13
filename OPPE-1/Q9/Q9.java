// WAp to read a string & print the count of vowels in it.. CASE INSENSITIVE

import java.util.Scanner;

class Q9{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your word: ");
        String word = sc.nextLine();
        int count = 0;

        char [] vowels = {'A','E','I','O','U','a','e','i','o','u'};

        for ( int i = 0; i < word.length(); i ++){
            for ( int j = 0; j < vowels.length; j ++){
                if ( word.charAt(i) == vowels[j]){
                    count++;
                }
            }
        }
        System.out.println("Total vowels: " + " " + (count));
    }
}