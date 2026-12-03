import java.util.Scanner;

public class Main {
    static void main() {
        System.out.println("Say something :");
        Scanner scanner = new Scanner(System.in);
        String userInput = scanner.nextLine();
        System.out.println("You said : " + userInput);
    }
}
