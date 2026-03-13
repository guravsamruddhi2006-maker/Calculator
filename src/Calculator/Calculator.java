package Calculator;

import java.util.*;

public class Calculator {
    public static void main(String[] args){
        boolean play = false;
        Scanner sc = new Scanner(System.in);
//        System.out.println("Enter the value a: ");
//        int a = sc.nextInt();
//        System.out.println("Enter the value b: ");
//        int b = sc.nextInt();
//        System.out.println("Enter your choice: ");
//        int choice = sc.nextInt();
        while(!play) {
            System.out.println("Enter the value a: ");
            int a = sc.nextInt();
            System.out.println("Enter the value b: ");
            int b = sc.nextInt();
            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            switch (choice) {

                case 1:
                    System.out.println(a + b);
                    break;
                case 2:
                    System.out.println(a - b);
                    break;
                case 3:
                    System.out.println(a * b);
                    break;
                case 4:
                    if (b != 0) {
                        System.out.println(a / b);
                        break;
                    } else System.out.println("b value can't ZERO");
                case 5:
                    System.out.println(a % b);

                    break;
                case 6:
                    play = true;
                default:
                    System.out.println("Invalid Choice");
            }
        }



    }
}
