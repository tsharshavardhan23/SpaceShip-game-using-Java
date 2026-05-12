public class Collision {

    // Rectangle collision detection
    public static boolean checkCollision(GameObject a, GameObject b) {

        return a.getX() < b.getX() + b.getSize() &&
                a.getX() + a.getSize() > b.getX() &&
                a.getY() < b.getY() + b.getSize() &&
                a.getY() + a.getSize() > b.getY();
    }
}