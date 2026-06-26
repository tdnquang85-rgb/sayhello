import java.util.Scanner;

public class SayHello {
    public static void main(String[] args) {
        System.out.print("hello display");
        Scanner scanner = new Scanner(System.in);
        String name;
        System.out.print("input your name: ");
        name = scanner.nextLine();
        System.out.print("hello " + name);
        scanner.close();
    }// main
}// class