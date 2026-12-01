# TreeGraphics

An interactive JavaFX app for exploring a **binary search tree**: insert, search and delete keys and watch the tree redraw, with the search path highlighted. The project also contains standalone **AVL tree** and **B-tree** implementations with unit tests.

![Searching for 30 highlights the path 50 → 25 → 30](docs/screenshot.png)

## Features

- **Live tree drawing.** The tree is redrawn on every change and scales with the window size.
- **Insert / Delete.** Type a whole number in the key field and press the button. Duplicate keys are ignored; a node with two children is replaced by its in-order successor.
- **Search.** Highlights every node and edge on the path from the root to the key.
- **Traversals.** *Inorder*, *Preorder* and *Postorder* print the keys in the bar at the top of the window.
- **Clear.** Empties the tree after a confirmation.
- Error dialogs for non-numeric input and for keys that are not in the tree.
- The tree starts with the keys `50 25 30 12 10 75 70 80 110`.

The AVL tree and B-tree are not shown in the UI yet. They are library classes you can use from code or tests.

## Requirements

- JDK 17 or newer
- Maven 3.8 or newer

JavaFX (OpenJFX 21) is downloaded by Maven, so you do not need to install it separately.

## Build and run

```bash
mvn javafx:run      # compile and launch the app
mvn test            # run the unit tests
mvn package         # compile, test and build target/tree-graphics-1.0.0.jar
```

**IntelliJ IDEA:** *File → Open* and select `pom.xml`. To run, use the Maven tool window: *Plugins → javafx → javafx:run*. Running `App` directly also works if you add the JavaFX modules to the VM options, for example `--module-path <path-to-javafx-sdk>/lib --add-modules javafx.controls,javafx.fxml`.

## Project structure

```
TreeGraphics/
├── pom.xml                         Maven build (JavaFX 21, JUnit 5, Java 17)
├── docs/screenshot.png
└── src/
    ├── main/java/treegraphics/
    │   ├── App.java                JavaFX entry point; loads tree-view.fxml
    │   ├── ui/
    │   │   ├── TreeViewController  Button handlers, input parsing, error dialogs
    │   │   ├── TreeCanvas          Draws the BST and highlights a search path
    │   │   └── shapes/             NodeCircle, EdgeLine and their color Palette
    │   └── structures/
    │       ├── bst/                BinarySearchTree, TreeNode, TreeIterator,
    │       │                       TraversalOrder, TreeException
    │       ├── avl/                AVLTree (self-balancing BST)
    │       └── btree/              BTree<T> (CLRS-style, configurable minimum degree)
    ├── main/resources/treegraphics/ui/
    │   ├── tree-view.fxml          Window layout
    │   └── tree-view.css           Dark theme
    └── test/java/treegraphics/structures/
        └── bst/, avl/, btree/      JUnit 5 tests
```

The data structures in `structures` have no JavaFX dependency. The UI depends on them, never the other way round.

## Using the data structures

```java
BinarySearchTree bst = new BinarySearchTree();
bst.insert(50);
bst.insert(25);
bst.pathTo(25);                      // [50, 25]
new TreeIterator(bst, TraversalOrder.INORDER).forEachRemaining(System.out::println);

AVLTree avl = new AVLTree();
for (int k = 1; k <= 7; k++) avl.insert(k);
avl.height();                        // 3

BTree<String> btree = new BTree<>(3);  // minimum degree t = 3
btree.insert("kiwi");
btree.contains("kiwi");              // true
```

## How the drawing works

Each level of the tree gets an equal horizontal band of the canvas (`height / treeHeight`). A node is centered in the horizontal slice it was given, and its left and right children split that slice in half. Edges are drawn first and circles on top, so lines never cover the keys.
