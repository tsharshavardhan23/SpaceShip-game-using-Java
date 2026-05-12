public class Bullet extends GameObject {

    private double speed = 8;

    public Bullet(double x, double y) {

        super(x, y, 20, "/assets/bullet.png");
    }

    @Override
    public void update() {

        // Move bullet upward
        y -= speed;
    }

    // Check if bullet leaves screen
    public boolean isOffScreen() {

        return y < -20;
    }
}