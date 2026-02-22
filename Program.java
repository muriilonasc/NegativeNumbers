package application;

import java.util.Scanner;

public class Program {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements: ");
        int n = sc.nextInt();
        int[] vect = new int[n];
        int i = 0;

        System.out.println("Numbers: ");
        for(i=0; i< vect.length; i++) {
            vect[i] = sc.nextInt();
        }
        System.out.println("Negative numbers: ");
        for(int number: vect){
            if(number < 0){
                System.out.println(number);
            }
        }
        sc.close();
    }
}
