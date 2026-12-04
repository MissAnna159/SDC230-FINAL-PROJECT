public class VIPPlayer extends Player {

    public VIPPlayer(String name, int playerNumber) {
        super(name, playerNumber);
    }

    public void announce() {
        System.out.println(name + " (VIP) says: Bring on the premium Bingo experience!");
    }

    public void performAction() {
        System.out.println(name + " (VIP) uses a special lucky dauber!");
        gainXP(8);   // VIP gets more XP
    }

    public String toString() {
        return "VIP Player #" + playerNumber + ": " + name 
             + " | Level " + level + " | XP " + xp + " | Score " + score;
    }
}