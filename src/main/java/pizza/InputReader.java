package pizza;

import java.util.Scanner;

public class InputReader {

    public int read() {
        Scanner scan = new Scanner(System.in);
        while(true) {
            try {
                int number = Integer.parseInt(scan.nextLine());
                if (number >= 0) {
                    return number;
                }
                System.out.println("Invalid input try again.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input try again.");
            }
        }
    }

}

