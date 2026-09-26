import java.util.*;

public class diceRoll {

    static void DiceArt (int roll) {

        String die1 = """
                 -------
                |       |
                |   *   |
                |       |
                 -------
        """;

        String die2 = """
                 -------
                | *     |
                |       |
                |     * |
                 -------
        """;

        String die3 = """
                 -------
                | *     |
                |   *   |
                |     * |
                 -------
        """;

        String die4 = """
                 -------
                | *   * |
                |       |
                | *   * |
                 -------
        """;

        String die5 = """
                 -------
                | *   * |
                |   *   |
                | *   * |
                 -------
        """;
        
        String die6 = """
                 -------
                | *   * |
                | *   * |
                | *   * |
                 -------
        """;

        switch (roll) {
            case 1 -> System.out.print (die1);
            case 2 -> System.out.print (die2);
            case 3 -> System.out.print (die3);
            case 4 -> System.out.print (die4);
            case 5 -> System.out.print (die5);
            case 6 -> System.out.print (die6);
            default -> System.out.println ("Invalid Roll");
        }

    }

    @SuppressWarnings("ConvertToTryWithResources")
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random ran = new Random();

        int total=0;

        System.out.print ("Choose Your Quantity of Dice: ");
        int numOfDice = sc.nextInt();

        if (numOfDice < 0) {
            System.out.println ("Quantity of Dice can't be Negative.");
        }
        else {
            for (int i=1; i<=numOfDice; i++) {
                int roll = ran.nextInt(1, 7);
                DiceArt(roll);
                total+=roll;
            }
            System.out.printf ("\nTotal Rolled Value: %d", total);
        }
        
        sc.close();
    }
}