package U018_TicTacToe;

public class Player {
    private String symbol; // X oder O  ❌ ⭕
    private String name;

    public Player(String symbol, String name) {
        this.symbol = symbol;
        this.name = name;
    }

    // Getter für name und symbol
    public String getName() { return name; }
    public String getSymbol() { return symbol; }
}
