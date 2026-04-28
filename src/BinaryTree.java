//codigo de https://artofcoding.tech/finding-elements-in-a-bst/

public class BinaryTree<E extends Comparable<E>> {

    private Node root;

    public BinaryTree()
    {
        this.root=null;
    }

    private class Node {
        E value;
        Node left;
        Node right;

        Node(E value) {
            this.value = value;
        }
    }

    public void add(E value) 
    {
        root = addRecursive(root, value);
    }

    private Node addRecursive(Node current, E value) {
        if (current == null) {
            return new Node(value);
        }

        int cmp = value.compareTo(current.value);

        if (cmp < 0) {
            current.left = addRecursive(current.left, value);
        } else if (cmp > 0) {
            current.right = addRecursive(current.right, value);
        } else {
            // clave duplicada → puedes decidir reemplazar o ignorar
            current.value = value; 
        }

        return current;
    }

        public void inOrder() {
        inOrderRecursive(root);
    }

    private void inOrderRecursive(Node current) {
        if (current != null) {
            inOrderRecursive(current.left);
            System.out.println(current.value);
            inOrderRecursive(current.right);
        }
    }


    public Association<String, String> searchByKey(String key) {
    return searchByKeyRecursive(root, key.toLowerCase());
}

    private Association<String, String> searchByKeyRecursive(Node current, String key) 
    {
        if (current == null) {
            return null;
        }

        Association<String, String> assoc = (Association<String, String>) current.value; //pierde el valor generico pero en esta ht solo se usa ese tipo de dato
        String currentKey = assoc.getKey();

        int cmp = key.compareTo(currentKey);

        if (cmp == 0) {
            return assoc;
        } else if (cmp < 0) {
            return searchByKeyRecursive(current.left, key);
        } else {
            return searchByKeyRecursive(current.right, key);
        }
    }
}

