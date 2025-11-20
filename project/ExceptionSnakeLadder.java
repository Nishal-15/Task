import java.util.*;

public class ExceptionSnakeLadder {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int p1 = 0, p2 = 0, board = 0;

        try {
            System.out.println("=== SNAKE & LADDER (EXCEPTION HANDLING) ===");
            System.out.println("1. Easy – 50");
            System.out.println("2. Medium – 75");
            System.out.println("3. Hard – 100");
            System.out.print("Choose Stage: ");

            int choice = sc.nextInt();

            if (choice == 1) board = 50;
            else if (choice == 2) board = 75;
            else if (choice == 3) board = 100;
            else throw new Exception("Invalid Choice!");

            while (p1 < board && p2 < board) {
                sc.nextLine();
                System.out.print("\nPlayer 1 → Press ENTER to roll");
                sc.nextLine();
                int dice1 = (int)(Math.random()*6) + 1;
                p1 += dice1;
                if (p1 > board) p1 -= dice1;
                System.out.println("Player 1 rolled: " + dice1 + " → Position: " + p1);

                if (p1 == board) break;

                System.out.print("\nPlayer 2 → Press ENTER to roll");
                sc.nextLine();
                int dice2 = (int)(Math.random()*6) + 1;
                p2 += dice2;
                if (p2 > board) p2 -= dice2;
                System.out.println("Player 2 rolled: " + dice2 + " → Position: " + p2);
            }

            System.out.println((p1 == board) ? "\n🏆 Player 1 Wins!" : "\n🏆 Player 2 Wins!");

        } catch (InputMismatchException e) {
            System.out.println("\n❌ Error: Please enter numbers only!");
        } catch (Exception e) {
            System.out.println("\n❌ " + e.getMessage());
        }
    }
}
