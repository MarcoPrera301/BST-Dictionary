import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


public class TextReader {
    
    public static List<String> read() {
        Path filePath = Paths.get("texto.txt");
        try {
            String content = Files.readString(filePath);
            return parseContent(content);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return null;
    }

    private static List<String> parseContent(String content) {
        List<String> sentence = new ArrayList<>();
        content=content.toLowerCase();
        
        String[] lines = content.trim().split("\\s+");

        for (String line : lines) 
        {

            //separa puntuacion de la palabra
            String cleanWord = line.replaceAll("^[^a-zA-Z]+|[^a-zA-Z]+$", "");


            if (cleanWord.isEmpty()) continue;

            sentence.add(cleanWord);
        }
        return sentence;
    }
}
