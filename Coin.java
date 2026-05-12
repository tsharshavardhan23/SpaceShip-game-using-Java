public class Coin extends GameObject {

    // Constructor
    public Coin(double x, double y) {

        // Load coin image
        super(x, y, 35, "/assets/coin.png");
    }

    // Coin logic
    @Override
    public void update() {

        // Future upgrades:
        // spinning animation
        // floating effect
    }
}