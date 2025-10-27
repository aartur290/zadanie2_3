import java.util.Scanner;

public class Main
{
  public static void main(String[] args)
  {
    Scanner scanner = new Scanner(System.in);
    System.out.print("Enter a number: ");
    int a = scanner.nextInt();
    System.out.print("Enter secound number: ");
    int b = scanner.nextInt();
    System.out.println("Square of a and b equals: " + (a * a + b * b));

  }

}