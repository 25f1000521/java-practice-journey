//Consider the program given below. 
//Complete the program according to the instructions provided in the comments such that the program satisfies the given test cases.

import java.util.*;

class Rectangle{
    int w; // width
    int h; // height

    public void setw(int w){
        this.w = w;
    }
    public void seth(int h){
        this.h = h;
    }
    public int area(){
        return ( w*h );
    }
}

public class FClass{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int w = Integer.parseInt(sc.nextLine());
        int h = Integer.parseInt(sc.nextLine());
        Rectangle r = new Rectangle();
        r.setw(w);
        r.seth(h);
        int area = r.area();
        System.out.print(area);
    }
}