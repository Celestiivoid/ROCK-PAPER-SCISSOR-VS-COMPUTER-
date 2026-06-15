import java.util.Scanner;
import java.util.Random;
public class RPS {
    static Scanner scanner = new Scanner(System.in);
    public static void main(String[] args) {
        while(true) {
            System.out.println("ROCK-PAPER-SCISSOR GAME!");
            System.out.println("[1] PLAY");
            System.out.println("[2] EXIT");

            System.out.println("Enter an option: ");
            int option = -1;

            try {
                option = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Out of range.");
                continue;
            }

            switch(option) {
                case 1 -> GAME();
                case 2 -> {
                    while(true) {
                        System.out.println("Do you want to exit? (Yes/No)");
                        String action = scanner.nextLine();

                        if(action.equalsIgnoreCase("No")) {
                            break;
                        }
                        else if(action.equalsIgnoreCase("Yes")) {
                            return;
                        }
                        System.out.println("Invalid input.");
                    }
                }
                default -> System.out.println("Out of range! try again!");
            }
        }
    }
    static void GAME() {
        int cScore = 0;
        int pScore = 0;
        while(true) {
            Random random = new Random();
            int computerChoice = random.nextInt(1,4);

            System.out.println("\nROCK-PAPER-SCISSOR");
            System.out.println("[1] Rock");
            System.out.println("[2] Paper");
            System.out.println("[3] Scissor");
            System.out.println("PICK: ");
            int pick = -1;

            try {
                pick = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice!");
                continue;
            }

            /* PLAYER BLOCK */
            if(pick == 1) {
                System.out.println("You chose: Rock!");
            }
            else if(pick == 2) {
                System.out.println("You chose: Paper!");
            }
            else if(pick == 3) {
                System.out.println("You chose: Scissor!");
            }
            else {
                System.out.println("Invalid choice!");
                continue;
            }

            /* COMPUTER BLOCK */
            if(computerChoice == 1) {
                System.out.println("The computer chose: Rock!");
            }
            else if(computerChoice == 2) {
                System.out.println("The computer chose: Paper!");
            }
            else if(computerChoice == 3) {
                System.out.println("The computer chose: Scissor!");
            }

            /*SCORING BLOCK */
            if(pick == computerChoice) {
                System.out.println("Tie!");
                System.out.println("Player: " + pScore);
                System.out.println("Computer: " + cScore);
            }
            else if(
                (pick == 1 && computerChoice == 3) ||
                (pick == 2 && computerChoice == 1) ||
                (pick == 3 && computerChoice == 2)
            ) {
                pScore++;
                System.out.println("SCORE: ");
                System.out.println("Player: " + pScore);
                System.out.println("Computer: " + cScore);
                System.out.println("Player scored!");
            }
            else {
                cScore++;
                System.out.println("SCORE: ");
                System.out.println("Player: " + pScore);
                System.out.println("Computer: " + cScore);
                System.out.println("Computer scored!");
            }
            if(pScore >= 3) {
                    System.out.println("Player wins!");
                }
            if(cScore >= 3) {
                    System.out.println("Computer wins!");
                }

            while(pScore == 3 || cScore == 3) {
                System.out.println("Rematch? (Yes/No) ");
                String rematch = scanner.nextLine();
                if(rematch.equalsIgnoreCase("Yes")) {
                    pScore = 0;
                    cScore = 0;
                    break;
                }
                else if(rematch.equalsIgnoreCase("No")) {
                    return;
                }
                System.out.println("Invalid input.");
            }
        }
    }
}