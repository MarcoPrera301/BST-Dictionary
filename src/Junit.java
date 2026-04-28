import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;

import org.junit.Test;

public class Junit {
    @Test
    public void testAddAndSearch() {
        BinaryTree<Association<String, String>> tree = new BinaryTree<>();

        tree.add(new Association<>("house", "casa"));
        tree.add(new Association<>("dog", "perro"));
        tree.add(new Association<>("town", "pueblo"));

        Association<String, String> result = tree.searchByKey("house");

        assertNotNull(result);
        assertEquals("casa", result.getValue());
    }

    @Test
    public void testBSTStructure() {
        BinaryTree<Association<String, String>> tree = new BinaryTree<>();

        tree.add(new Association<>("m", "m"));
        tree.add(new Association<>("a", "a"));
        tree.add(new Association<>("z", "z"));

        assertEquals("a", tree.searchByKey("a").getValue());
        assertEquals("m", tree.searchByKey("m").getValue());
        assertEquals("z", tree.searchByKey("z").getValue());
    }

    @Test
    public void testSearchNotFound() {
        BinaryTree<Association<String, String>> tree = new BinaryTree<>();

        tree.add(new Association<>("dog", "perro"));

        Association<String, String> result = tree.searchByKey("cat");

        assertNull(result);
    }


}
