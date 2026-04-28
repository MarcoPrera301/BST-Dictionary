import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


public class DictionaryReader {
    public static List<Association<String,String>> read() {
        Path filePath = Paths.get("diccionario.txt");
        try {
            String content = Files.readString(filePath);
            return parseContent(content);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return null;
    }

    private static List<Association<String,String>> parseContent(String content) {
        List<Association<String,String>> dictionary = new ArrayList<>();
        content=content.toLowerCase();
        content=content.replace("("," ");
        content=content.replace(")"," ");
        String[] lines = content.trim().split("\n");

        for (String line : lines) {

            String trimmed = line.trim();      
            if (!trimmed.isEmpty()) {
                String[] pair=line.split(",", 2);
                if(pair.length==2)
                {
                    Association<String,String> pair1=new Association<String,String>(pair[0].trim(),pair[1].trim());
                    dictionary.add(pair1);
                }
            }
        }
        return dictionary;
    }
}