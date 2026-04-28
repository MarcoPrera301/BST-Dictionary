import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;


// public class DictionaryReader {
//     public static List<ScriptToken> read() {
//         Path filePath = Paths.get("diccionario.txt");
//         try {
//             String content = Files.readString(filePath);
//             return parseInstructions(content);
//         } catch (IOException e) {
//             System.err.println("Error reading file: " + e.getMessage());
//         }
//         return null;
//     }

//     private static List<ScriptToken> parseInstructions(String content) {
//         List<ScriptToken> instructions = new ArrayList<>();
//         String[] lines = content.trim().split(" ");
//         for (String line : lines) {
//             String trimmed = line.trim();
//             if (!trimmed.isEmpty()) {
//                 instructions.add(new ScriptToken(trimmed));
//             }
//         }
//         return instructions;
//     }
// }