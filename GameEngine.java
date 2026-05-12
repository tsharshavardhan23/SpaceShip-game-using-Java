import java.util.ArrayList;

public class GameEngine {

    private ArrayList<GameObject> objects = new ArrayList<>();

    // Add objects
    public void addObject(GameObject obj) {
        objects.add(obj);
    }

    // Return all objects
    public ArrayList<GameObject> getObjects() {
        return objects;
    }
}