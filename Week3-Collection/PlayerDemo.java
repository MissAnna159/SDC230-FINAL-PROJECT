import java.util.ArrayList;

public class PlayerDemo {

    public static void main(String[] args) {
        ArrayList<Player> players = new ArrayList<>();

        players.add(new RegularPlayer("Anna", 1));
        players.add(new VIPPlayer("Carlos", 2));
        players.add(new GuestPlayer("Sam", 3));

        System.out.println("=== Player Roster ===");
        for (Player p : players) {
            System.out.println(p);
        }

        System.out.println();
        System.out.println("=== Different player types ===");
        for (Player p : players) {
            p.announce();
        }
    }
}
