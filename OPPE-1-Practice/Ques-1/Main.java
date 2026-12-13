// Class Student has name (String) and marks (double[]).

// Constructor initialises both.

// findTotal() sums all marks.

// In class Test, define static getMax(Student[]) returning the name of the student with the highest total.

// main is given — reads 3 students.

import java.util.*;

class Student{
    String name ;
    double [] marks;

    public Student( String name , double [] marks){
        this.name = name;
        this.marks = marks;
    }

    public String getName(){
        return name;
    }

    public double findTotal(){
        double total = 0;

        for ( double mark:marks){
            total += mark;
        }
        return total;
    }
}
class Test{
    public static String getMax(Student[] arr){
        Student s = arr[0];
        for ( int i = 1; i < arr.length; i ++){
            if ( arr[i].findTotal() > s.findTotal()){
                s = arr[i];
            }
        }
        return s.getName();
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Student [] arr = new Student[3]; // array to student object of student class up to 3 
        for ( int i = 0; i < 3; i++){
            String name = sc.next();
            double [] m = { sc.nextDouble(), sc.nextDouble(), sc.nextDouble()};
            arr[i] = new Student(name,m);
        }
        System.out.println(getMax(arr));
    }
}