import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<String> sentence =TextReader.read();
        List<Association<String,String>> dictionary=DictionaryReader.read();
        BinaryTree<Association<String,String>> tree= new BinaryTree<Association<String,String>>();


//inserto al arbol
        for(Association<String,String> asso:dictionary)
        {
            tree.add(asso);
        }


        System.out.println("=================Recorrido In Order==================");
        System.out.println("\n");

//recorrer in-order
        tree.inOrder();

        System.out.println("\n");

//traduccion
        String traduction="";

        for(String word:sentence)
        {
            Association<String,String> search= tree.searchByKey(word);
            if(search!=null)
            {
                traduction+= search.getValue()+" ";
            }
            else
            {
                traduction+= "*"+word+"* ";
            }
        }


        System.out.println("=================Traduccion==================");
        System.out.println("\n");
        System.out.println(traduction);
        System.out.println("\n");
    }
}