import java.util.Scanner;

public class GameOperators {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int p1 = 0, p2 = 0;
        int board;

        System.out.println("=== SNAKE & LADDER (OPERATORS) ===");
        System.out.println("1. Easy – 50");
        System.out.println("2. Medium – 75");
        System.out.println("3. Hard – 100");
        System.out.print("Choose Stage: ");
        int choice = sc.nextInt();

        board = (choice == 1) ? 50 : ((choice == 2) ? 75 : 100);

        while (p1 < board && p2 < board) {

            // 🎲 Player 1
            sc.nextLine();
            System.out.print("\nPlayer 1 → Press ENTER to roll");
            sc.nextLine();
            int dice = (int)(Math.random()*6) + 1; // arithmetic operator
            p1 += dice; // assignment operator
            p1 = (p1 > board) ? (p1 - dice) : p1; // ternary + relational operators
            System.out.println("Player 1 rolled: " + dice + " → Position: " + p1);

            if (p1 == board) break; // logical + relational operator

            // 🎲 Player 2
            System.out.print("\nPlayer 2 → Press ENTER to roll");
            sc.nextLine();
            dice = (int)(Math.random()*6) + 1;
            p2 += dice;
            p2 = (p2 > board) ? (p2 - dice) : p2;
            System.out.println("Player 2 rolled: " + dice + " → Position: " + p2);
        }

        System.out.println((p1 == board) ? "\n🏆 Player 1 Wins!" : "\n🏆 Player 2 Wins!");
    }
}
