public class RegularPlayer extends Player {

    public RegularPlayer(String name, int playerNumber) {
        super(name, playerNumber);
    }

    public void announce() {
        System.out.println(name + " (Regular) says: Ready to play some Bingo!");
    }

    public void performAction() {
        System.out.println(name + " (Regular) carefully marks their card.");
        gainXP(5);
    }

    public String toString() {
        return "Regular Player #" + playerNumber + ": " + name 
             + " | Level " + level + " | XP " + xp + " | Score " + score;
    }
}