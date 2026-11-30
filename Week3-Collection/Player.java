// Parent class for all players (Week 3: inheritance base)
public class Player {
    protected String name;
    protected int playerNumber;

    public Player(String name, int playerNumber) {
        this.name = name;
        this.playerNumber = playerNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    public void setPlayerNumber(int playerNumber) {
        this.playerNumber = playerNumber;
    }

    // Method that subclasses override (polymorphism)
    public void announce() {
        System.out.println(name + " says: Let's play Bingo!");
    }

    @Override
    public String toString() {
        return "Player #" + playerNumber + ": " + name;
    }
}
