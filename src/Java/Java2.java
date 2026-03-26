package Java;

import java.util.Scanner;

public class Java2 {
    public static void main(String[] args) {


        int num1;
        int num2;

        int sum;


      Scanner obj1 = new Scanner(System.in);

        System.out.println("type a number");
        num1 = obj1.nextInt();

        System.out.println("type a number");
        num2 = obj1.nextInt();

        sum = num1 + num2;

        System.out.println(sum);

    }
}
