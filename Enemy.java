public class Enemy extends GameObject {

    // Enemy movement speed
    private double speed;

    // Constructor
    public Enemy(double x, double y) {

        // Load enemy spaceship image
        super(x, y, 60, "/assets/enemy.png");

        // Random enemy speed
        speed = 2 + Math.random() * 3;
    }

    // Enemy movement logic
    @Override
    public void update() {

        // Move downward
        y += speed;

        // Respawn at top when leaving screen
        if (y > 600) {

            y = -60;

            // Random horizontal position
            x = Math.random() * 740;

            // Randomize speed again
            speed = 2 + Math.random() * 3;
        }
    }
}