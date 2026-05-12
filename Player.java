public class Player extends GameObject {

    // Player movement speed
    private double speed = 5;

    // Constructor
    public Player(double x, double y) {

        // Load player spaceship image
        super(x, y, 60, "/assets/player.png");
    }

    // Player movement
    public void move(boolean up, boolean down, boolean left, boolean right) {

        if (up) {
            y -= speed;
        }

        if (down) {
            y += speed;
        }

        if (left) {
            x -= speed;
        }

        if (right) {
            x += speed;
        }

        // Screen boundaries

        // Left boundary
        if (x < 0) {
            x = 0;
        }

        // Right boundary
        if (x > 740) {
            x = 740;
        }

        // Top boundary
        if (y < 0) {
            y = 0;
        }

        // Bottom boundary
        if (y > 540) {
            y = 540;
        }
    }

    // Update player logic
    @Override
    public void update() {

        // Future upgrades:
        // shooting
        // animations
        // powerups
    }
}