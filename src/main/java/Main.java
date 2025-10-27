import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    Scanner scanner2 = new Scanner(System.in);
    System.out.println("Enter a number: ");
    int a = scanner.nextInt();
    System.out.println("Enter secound number: ");
    int b = scanner2.nextInt();
    System.out.println("Square of a and b equals: " + (a * a + b * b));

  }

}