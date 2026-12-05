package homeworks;

import java.io.File;
import java.io.IOException;
public class FileAnalyzerMain {
    public static void main(String[] args) {
        FileAnalyzer fa = new FileAnalyzer();
        File folder = new File("C:\\Users\\Asus\\Desktop\\java_projects\\java\\src\\homeworks");
        File file = new File(folder, "sample.txt");
        File newFileForBonusThree = new File(folder, "analysis.txt");
        try {
            if (!file.exists()) {
                boolean newFile = file.createNewFile();
                if (newFile) {
                    System.out.println("File created successfully");
                }
            }
            if (!newFileForBonusThree.exists()){
                boolean newFile = newFileForBonusThree.createNewFile();
                if (newFile) {
                    System.out.println("File created successfully");
                }
            }
            System.out.println(fa.readFile(file.getPath()));
            System.out.println("Total words: " + fa.countWords(file.getPath()));
            System.out.println("Total characters: " + fa.countCharacters(file.getPath()));
            System.out.println("Total lines: " + fa.countLines(file.getPath()));
            System.out.println("Repeat words: " + fa.countWordOccurrences(file.getPath(), "java"));
            System.out.println("The longest word is: " + fa.findLongestWord(file.getPath()));
            System.out.println("Character count: " + fa.countCharacter(file.getPath(), ' '));
            System.out.println("The longest line is: " + fa.findLongestLine(file.getPath()));
            System.out.println("Count sentences: " + fa.countSentences(file.getPath()));
            System.out.println("Replace word: " + fa.replaceWord(file.getPath(), "Java", "Node.js"));
            fa.writeAnalysisToFile(file.getPath(), newFileForBonusThree.getPath());
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}