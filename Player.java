public class Player {
    protected String name;
    protected int playerNumber;
    protected int score;
    protected int xp;
    protected int level;

    public Player(String name, int playerNumber) {
        this.name = name;
        this.playerNumber = playerNumber;
        this.score = 0;
        this.xp = 0;
        this.level = 1;
    }

    public String getName() {
        return name;
    }

    public int getPlayerNumber() {
        return playerNumber;
    }

    public int getScore() {
        return score;
    }

    public int getXp() {
        return xp;
    }

    public int getLevel() {
        return level;
    }

    // Add score and XP, then check for level up
    public void gainXP(int amount) {
        xp += amount;
        score += amount / 2;   // score is roughly half the XP earned

        // Level up every 20 XP
        while (xp >= level * 20) {
            level++;
            System.out.println(name + " leveled up! Now level " + level);
        }
    }

    // Basic action that subclasses can change
    public void performAction() {
        System.out.println(name + " focuses on the game.");
        gainXP(5);
    }

    public void announce() {
        System.out.println(name + " says: Let's play Bingo!");
    }

    public String toString() {
        return "Player #" + playerNumber + ": " + name 
             + " | Level " + level + " | XP " + xp + " | Score " + score;
    }
}