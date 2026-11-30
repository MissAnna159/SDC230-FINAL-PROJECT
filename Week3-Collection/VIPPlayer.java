public class VIPPlayer extends Player {

    public VIPPlayer(String name, int playerNumber) {
        super(name, playerNumber);
    }

    public void announce() {
        System.out.println(name + " (VIP) says: Bring on the premium Bingo experience!");
    }

    public String toString() {
        return "VIP Player #" + playerNumber + ": " + name;
    }
}
