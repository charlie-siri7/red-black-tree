// import static org.junit.Assert.*;
import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class RedBlackTreeTest {

    @Test
    public void insertTestEmpty() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(0);
        String treeString = redBlackTree.traversalString("In-Order");
        assertEquals(treeString, "In-Order Traversal: (value: 0, color: black, level: 0) ");
    }

    @Test
    public void insertTestOneLeftChild() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(67);
        redBlackTree.insert(33);
        String treeString = redBlackTree.traversalString("iIn-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 33, color: red, level: 1) ");
        expectedStringBuilder.append("(value: 67, color: black, level: 0) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void insertTestOneRightChild() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(33);
        redBlackTree.insert(67);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 33, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 67, color: red, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void insertTestManyLessThan() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(80);
        redBlackTree.insert(60);
        redBlackTree.insert(40);
        redBlackTree.insert(20);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 20, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 40, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 60, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 80, color: black, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void insertTestManyGreaterThan() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(20);
        redBlackTree.insert(40);
        redBlackTree.insert(60);
        redBlackTree.insert(80);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 20, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 40, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 60, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 80, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void insertTestManyGreaterThanAndLessThan() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void deleteTestMakeEmpty() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.delete(50);
        String treeString = redBlackTree.traversalString("In-Order");
        assertEquals(treeString, "Empty tree");
    }

    @Test
    public void deleteTestOneLeftChild() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.delete(25);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 75, color: red, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void deleteTestOneRightChild() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.delete(75);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 25, color: red, level: 1) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void deleteTestOneRoot() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.delete(50);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 25, color: red, level: 1) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 0) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void deleteTestManyLeft() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        redBlackTree.delete(25);
        redBlackTree.delete(12);
        redBlackTree.delete(37);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 50, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 87, color: black, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void deleteTestManyRight() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        redBlackTree.delete(75);
        redBlackTree.delete(87);
        redBlackTree.delete(62);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 12, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void deleteTestManyLeftAndRight() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        redBlackTree.delete(25);
        redBlackTree.delete(75);
        redBlackTree.delete(12);
        redBlackTree.delete(87);
        String treeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 37, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 62, color: black, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestInOrderWholeTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root,0, "In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        // expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestInOrderLeftSubTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root.leftChild,1, "In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        // expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestInOrderRightSubTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root.rightChild,1, "In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        // expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestPreOrderWholeTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root,0, "Pre-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestPreOrderLeftSubTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root.leftChild,1, "Pre-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestPreOrderRightSubTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root.rightChild,1, "Pre-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestPostOrderWholeTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root,0, "Post-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestPostOrderLeftSubTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root.leftChild,1, "Post-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void traversalTestPostOrderRightSubTree() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        String treeString = redBlackTree.traversal(redBlackTree.root.rightChild,1, "Post-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        assertEquals(treeString, expectedStringBuilder.toString());
    }

    @Test
    public void searchTestEmptyFalse() {
        RedBlackTree redBlackTree = new RedBlackTree();
        boolean found = redBlackTree.search(redBlackTree.root, 0);
        assertEquals(found, false);
    }

    @Test
    public void searchTestOneTrue() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        boolean found = redBlackTree.search(redBlackTree.root, 50);
        assertEquals(found, true);
    }

    @Test
    public void searchTestOneFalse() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        boolean found = redBlackTree.search(redBlackTree.root, 51);
        assertEquals(found, false);
    }

    @Test
    public void searchTestManyTrueRoot() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        boolean found = redBlackTree.search(redBlackTree.root, 50);
        assertEquals(found, true);
    }

    @Test
    public void searchTestManyTrueLeft() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        boolean found = redBlackTree.search(redBlackTree.root, 37);
        assertEquals(found, true);
    }

    @Test
    public void searchTestManyTrueRight() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        boolean found = redBlackTree.search(redBlackTree.root, 62);
        assertEquals(found, true);
    }

    @Test
    public void searchTestManyFalse() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        redBlackTree.insert(12);
        redBlackTree.insert(37);
        redBlackTree.insert(87);
        redBlackTree.insert(62);
        boolean found = redBlackTree.search(redBlackTree.root, 51);
        assertEquals(found, false);
    }

    @Test
    public void insertAndDeleteTestTwoLevelsBottomHalfFull() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(33);
        redBlackTree.insert(67);
        redBlackTree.insert(17);
        redBlackTree.insert(83);
        String fullTreeString = redBlackTree.traversalString("In-Order");
        boolean foundFull = redBlackTree.search(redBlackTree.root,33);
        redBlackTree.delete(17);
        redBlackTree.delete(67);
        redBlackTree.delete(50);
        redBlackTree.delete(33);
        redBlackTree.delete(83);
        String emptyTreeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        boolean foundEmpty = redBlackTree.search(redBlackTree.root,33);
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 17, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 33, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 67, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 83, color: red, level: 2) ");
        assertEquals(fullTreeString, expectedStringBuilder.toString());
        assertEquals(emptyTreeString, "Empty tree");
        assertEquals(foundFull, true);
        assertEquals(foundEmpty, false);
    }

    @Test
    public void insertAndDeleteTestTwoLevelsBottomFull() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(37);
        redBlackTree.insert(62);
        redBlackTree.insert(12);
        redBlackTree.insert(87);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        String fullTreeString = redBlackTree.traversalString("In-Order");
        boolean foundFull = redBlackTree.search(redBlackTree.root, 62);
        redBlackTree.delete(12);
        redBlackTree.delete(75);
        redBlackTree.delete(62);
        redBlackTree.delete(50);
        redBlackTree.delete(37);
        redBlackTree.delete(25);
        redBlackTree.delete(87);
        String emptyTreeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        boolean foundEmpty = redBlackTree.search(redBlackTree.root,62);
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 12, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 37, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 62, color: red, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 87, color: red, level: 2) ");
        assertEquals(fullTreeString, expectedStringBuilder.toString());
        assertEquals(emptyTreeString, "Empty tree");
        assertEquals(foundFull, true);
        assertEquals(foundEmpty, false);
    }

    @Test
    public void insertAndDeleteTestThreeLevelsBottomHalfFull() {
        RedBlackTree redBlackTree = new RedBlackTree();
        redBlackTree.insert(50);
        redBlackTree.insert(37);
        redBlackTree.insert(18);
        redBlackTree.insert(62);
        redBlackTree.insert(69);
        redBlackTree.insert(12);
        redBlackTree.insert(31);
        redBlackTree.insert(87);
        redBlackTree.insert(82);
        redBlackTree.insert(25);
        redBlackTree.insert(75);
        String fullTreeString = redBlackTree.traversalString("In-Order");
        boolean foundFull = redBlackTree.search(redBlackTree.root, 18);
        redBlackTree.delete(12);
        redBlackTree.delete(75);
        redBlackTree.delete(82);
        redBlackTree.delete(62);
        redBlackTree.delete(31);
        redBlackTree.delete(50);
        redBlackTree.delete(69);
        redBlackTree.delete(37);
        redBlackTree.delete(18);
        redBlackTree.delete(25);
        redBlackTree.delete(87);
        String emptyTreeString = redBlackTree.traversalString("In-Order");
        StringBuilder expectedStringBuilder = new StringBuilder();
        boolean foundEmpty = redBlackTree.search(redBlackTree.root, 82);
        expectedStringBuilder.append("In-Order Traversal: ");
        expectedStringBuilder.append("(value: 12, color: black, level: 2) ");
        expectedStringBuilder.append("(value: 18, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 25, color: black, level: 3) ");
        expectedStringBuilder.append("(value: 31, color: red, level: 4) ");
        expectedStringBuilder.append("(value: 37, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 50, color: black, level: 2) ");
        expectedStringBuilder.append("(value: 62, color: black, level: 0) ");
        expectedStringBuilder.append("(value: 69, color: black, level: 2) ");
        expectedStringBuilder.append("(value: 75, color: red, level: 3) ");
        expectedStringBuilder.append("(value: 82, color: black, level: 1) ");
        expectedStringBuilder.append("(value: 87, color: black, level: 2) ");
        assertEquals(fullTreeString, expectedStringBuilder.toString());
        assertEquals(emptyTreeString, "Empty tree");
        assertEquals(foundFull, true);
        assertEquals(foundEmpty, false);
    }
}