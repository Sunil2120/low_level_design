import java.util.*;

//high memory usage
/*class Tree{
    //attributes that changes
    private int x;
    private int y;

    //attributes that remains constant
    private String name;
    private String color;
    private String texture;

    public Tree(int x, int y, String name, String color, String texture){
        this.x = x;
        this.y = y;
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(){
        System.out.println("Drawing tree at ( "+x+" , "+y+" ) of type "+name);
    }
}

class Forest{
    private List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, String color, String texture){
        Tree tree = new Tree(x, y, name, color, texture);
        trees.add(tree);
    }

    public void draw(){
        for(Tree tree : trees) tree.draw();
    }
}*/

class TreeType {
    private String name;
    private String color;
    private String texture;

    public TreeType(String name, String color, String texture) {
        this.name = name;
        this.color = color;
        this.texture = texture;
    }

    public void draw(int x, int y) {
        System.out.println("Drawing tree at ( " + x + " , " + y + " ) of type " + name + " color " + color + " texture "
                + texture);
    }

}

class Tree {
    // attributes that changes
    private int x;
    private int y;

    // attributes that remains constant
    private TreeType treeType;

    public Tree(int x, int y, TreeType treeType) {
        this.x = x;
        this.y = y;
        this.treeType = treeType;
    }

    public void draw() {
        treeType.draw(x, y);
    }

}

class TreeFactory {
    static private Map<String, TreeType> treeTypeMap = new HashMap<>();

    static public TreeType createTreeType(String name, String color, String texture) {
        String key = name + "-" + color + "-" + texture;
        if (!treeTypeMap.containsKey(key)) {
            TreeType treeType = new TreeType(name, color, texture);
            treeTypeMap.put(key, treeType);
        }
        return treeTypeMap.get(key);
    }
}

class Forest {
    private List<Tree> trees = new ArrayList<>();

    public void plantTree(int x, int y, String name, String color, String texture) {
        // TreeType treeType = new TreeType(name, color, texture);//we are creating new
        // object everytime which is redudant
        TreeType treeType = TreeFactory.createTreeType(name, color, texture);// memory efficient
        Tree tree = new Tree(x, y, treeType);
        trees.add(tree);
    }

    public void draw() {
        for (Tree tree : trees)
            tree.draw();
    }
}

class Main {
    public static void main(String[] args) {
        Forest forest = new Forest();

        for (int i = 0; i < 10000; i++) {
            forest.plantTree(i, i, "Oak", "Green", "Rough");// only one object of ("Oak", "Green", "Rough") will be
                                                            // created
        }

        forest.draw();
    }
}