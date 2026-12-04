public class GuestPlayer extends Player {

    public GuestPlayer(String name, int playerNumber) {
        super(name, playerNumber);
    }

    public void announce() {
        System.out.println(name + " (Guest) says: Just visiting, but I'll try my luck!");
    }

    public void performAction() {
        System.out.println(name + " (Guest) cheers for everyone!");
        gainXP(4);
    }

    public String toString() {
        return "Guest Player #" + playerNumber + ": " + name 
             + " | Level " + level + " | XP " + xp + " | Score " + score;
    }
}