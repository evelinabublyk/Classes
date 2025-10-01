import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static boolean auto = true;

    public static void main(String[] args) {
        while (true) {
            System.out.println("1) Create a class MyTime, which represents time");
            System.out.println("2) Create a class MyDecimal, which represents a fraction");
            System.out.println("0) Exit");

            int menuChoice = sc.nextInt();

            switch (menuChoice) {
                case 1:
                    taskMyTime();
                    break;
                case 2:
                    taskMyDecimal();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid input, try again");
            }
        }
    }

    static void taskMyTime(){

    }
    static void taskMyDecimal(){

    }
}
