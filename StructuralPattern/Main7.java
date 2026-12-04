package StructuralPattern;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// 1. Flyweight Class (Stores Intrinsic / Shared State)
class TreeType {
    private final String name;
    private final String color;
    private final String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    // Receives extrinsic state (x, y) as parameters
    public void draw(int x, int y) {
        System.out.println("Drawing " + name + " tree [Color: " + color +
                ", Texture: " + texture + "] at (" + x + ", " + y + ")");
    }
}

// 2. Flyweight Factory (Caches and reuses TreeType objects)
class TreeFactory {
    private static final Map<String, TreeType> treeTypes = new HashMap<>();

    public static TreeType getTreeType(String name, String color, String texture) {
        String key = name + "_" + color + "_" + texture;

        if (!treeTypes.containsKey(key)) {
            treeTypes.put(key, new TreeType(name, color, texture));
            System.out.println("--> Created new TreeType: " + key);
        }
        return treeTypes.get(key);
    }

    public static int getTotalTreeTypesCreated() {
        return treeTypes.size();
    }
}

// 3. Context Class (Stores Extrinsic / Unique State + Reference to Flyweight)
class Tree {
    private final int x;
    private final int y;
    private final TreeType type;

    public Tree(int x, int y, TreeType type) {
        this.x = x;
        this.y = y;
        this.type = type;
    }

    public void draw() {
        type.draw(x, y);
    }
}

// 4. Client Class (Manages the collection of Trees)
class Forest {
    private final List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, String color, String texture) {
        TreeType type = TreeFactory.getTreeType(name, color, texture);
        Tree tree = new Tree(x, y, type);
        trees.add(tree);
    }

    public void draw() {
        for (Tree tree : trees) {
            tree.draw();
        }
    }
}

// 5. Driver / Main Class
public class Main7 {
    public static void main(String[] args) {
        Forest forest = new Forest();

        // Planting 5 trees, but only 2 unique TreeTypes will actually be created in memory
        forest.plantTree(10, 20, "Oak", "Green", "Rough");
        forest.plantTree(30, 40, "Oak", "Green", "Rough");
        forest.plantTree(50, 60, "Pine", "Dark Green", "Smooth");
        forest.plantTree(70, 80, "Oak", "Green", "Rough");
        forest.plantTree(90, 100, "Pine", "Dark Green", "Smooth");

        System.out.println("\n--- Rendering Forest ---");
        forest.draw();

        System.out.println("\nTotal Tree objects planted: 5");
        System.out.println("Total TreeType objects in memory: " + TreeFactory.getTotalTreeTypesCreated());
    }
}
