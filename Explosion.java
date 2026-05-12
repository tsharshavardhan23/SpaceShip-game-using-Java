public class Explosion extends GameObject {

    private int timer = 20;

    public Explosion(double x, double y) {

        super(x, y, 70, "/assets/explosion.png");
    }

    @Override
    public void update() {

        timer--;
    }

    public boolean isFinished() {

        return timer <= 0;
    }
}