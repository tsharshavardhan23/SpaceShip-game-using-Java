import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;

public abstract class GameObject {

    // Position and size
    protected double x;
    protected double y;
    protected double size;

    // Object image
    protected Image image;

    // Constructor
    public GameObject(double x, double y, double size, String imagePath) {

        this.x = x;
        this.y = y;
        this.size = size;

        // Load image from assets folder
        image = new Image(getClass().getResourceAsStream(imagePath));
    }

    // Update method for movement/logic
    public abstract void update();

    // Draw image on screen
    public void draw(GraphicsContext gc) {

        gc.drawImage(image, x, y, size, size);
    }

    // Collision detection
    public boolean isColliding(GameObject other) {

        return x < other.x + other.size &&
                x + size > other.x &&
                y < other.y + other.size &&
                y + size > other.y;
    }

    // Getters
    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getSize() {
        return size;
    }

    // Setters
    public void setX(double x) {
        this.x = x;
    }

    public void setY(double y) {
        this.y = y;
    }
}