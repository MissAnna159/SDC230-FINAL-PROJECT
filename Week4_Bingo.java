import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Week4_Bingo {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        ArrayList<Player> players = new ArrayList<>();
        ArrayList<BingoCall> calledNumbers = new ArrayList<>();

        int choice = 0;
        int nextPlayerNumber = 1;

        System.out.println("********************************");
        System.out.println("*   WELCOME TO BINGO NIGHT!    *");
        System.out.println("*      (Week 4 - XP & Score)   *");
        System.out.println("********************************");
        System.out.println();

        while (choice != 6) {
            System.out.println("--- Bingo Menu ---");
            System.out.println("1. Add a player");
            System.out.println("2. Display players (with stats)");
            System.out.println("3. Draw a bingo number");
            System.out.println("4. Display called numbers");
            System.out.println("5. Player action (gain XP)");
            System.out.println("6. Quit");
            System.out.print("Enter your choice: ");

            if (!input.hasNextInt()) {
                System.out.println("Please enter a number from the menu.");
                input.nextLine();
                System.out.println();
                continue;
            }

            choice = input.nextInt();
            input.nextLine();
            System.out.println();

            if (choice == 1) {
                System.out.print("Enter player name: ");
                String name = input.nextLine().trim();
                if (name.isEmpty()) {
                    System.out.println("Name cannot be blank.");
                    System.out.println();
                } else {
                    System.out.println("Choose player type:");
                    System.out.println("1. Regular");
                    System.out.println("2. VIP");
                    System.out.println("3. Guest");
                    System.out.print("Type: ");

                    int type = 1;
                    if (input.hasNextInt()) {
                        type = input.nextInt();
                        input.nextLine();
                    }

                    Player newPlayer;
                    if (type == 2) {
                        newPlayer = new VIPPlayer(name, nextPlayerNumber);
                    } else if (type == 3) {
                        newPlayer = new GuestPlayer(name, nextPlayerNumber);
                    } else {
                        newPlayer = new RegularPlayer(name, nextPlayerNumber);
                    }

                    players.add(newPlayer);
                    nextPlayerNumber++;
                    System.out.println(newPlayer.getName() + " was added.");
                    System.out.println();
                }

            } else if (choice == 2) {
                if (players.isEmpty()) {
                    System.out.println("No players have been added yet.");
                } else {
                    System.out.println("--- Players ---");
                    for (Player p : players) {
                        System.out.println(p);
                    }
                }
                System.out.println();

            } else if (choice == 3) {
                if (calledNumbers.size() >= 75) {
                    System.out.println("All 75 numbers have already been called.");
                    System.out.println();
                } else {
                    int number;
                    boolean alreadyCalled;
                    do {
                        number = rand.nextInt(75) + 1;
                        alreadyCalled = false;
                        for (BingoCall call : calledNumbers) {
                            if (call.getNumber() == number) {
                                alreadyCalled = true;
                                break;
                            }
                        }
                    } while (alreadyCalled);

                    BingoCall newCall = new BingoCall(number);
                    calledNumbers.add(newCall);

                    System.out.println("Called number: " + newCall);
                    System.out.println("Numbers called so far: " + calledNumbers.size());

                    // All players gain a little XP and score when a number is drawn
                    if (!players.isEmpty()) {
                        System.out.println("Players gain experience!");
                        for (Player p : players) {
                            p.gainXP(3);
                        }
                    }
                    System.out.println();
                }

            } else if (choice == 4) {
                if (calledNumbers.isEmpty()) {
                    System.out.println("No numbers have been called yet.");
                } else {
                    System.out.println("--- Called Numbers ---");
                    for (BingoCall call : calledNumbers) {
                        System.out.println(call);
                    }
                }
                System.out.println();

            } else if (choice == 5) {
                if (players.isEmpty()) {
                    System.out.println("No players yet.");
                    System.out.println();
                } else {
                    System.out.println("--- Choose a player ---");
                    for (int i = 0; i < players.size(); i++) {
                        System.out.println((i + 1) + ". " + players.get(i).getName());
                    }
                    System.out.print("Player number: ");

                    if (input.hasNextInt()) {
                        int pick = input.nextInt();
                        input.nextLine();
                        if (pick >= 1 && pick <= players.size()) {
                            Player chosen = players.get(pick - 1);
                            chosen.performAction();
                            System.out.println("Updated: " + chosen);
                        } else {
                            System.out.println("Invalid player number.");
                        }
                    } else {
                        input.nextLine();
                        System.out.println("Please enter a number.");
                    }
                    System.out.println();
                }

            } else if (choice == 6) {
                System.out.println("Thanks for playing Bingo!");

            } else {
                System.out.println("Invalid choice. Please try again.");
                System.out.println();
            }
        }

        input.close();
    }
}