import java.util.Scanner;
final class ConsoleInput {
 static final Scanner SCANNER = new Scanner(System.in);
 static int number() { while(true) { try { return Integer.parseInt(SCANNER.nextLine().trim()); } catch(NumberFormatException e) { System.out.println("Invalid number. Try again:"); } } }
 static String password() { return SCANNER.nextLine(); }
}
