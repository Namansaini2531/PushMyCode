import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();
        int x = sc.nextInt();
        int y = sc.nextInt();

        int messi = (a * 2) + b;
        int ronaldo = (x * 2) + y;

        if (messi > ronaldo) {
            System.out.println("Messi");
        } 
        else if (ronaldo > messi) {
            System.out.println("Ronaldo");
        } 
        else {
            System.out.println("Equal");
        }

        sc.close();
    }
}