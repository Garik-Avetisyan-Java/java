package homeworks;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
public class FileAnalyzer {
    // Կարդալ ֆայլը և վերադարձնել դրա
    // ամբողջ պարունակությունը որպես String։
    public String readFile(String path) throws IOException {
        String total = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                total = total + (char) c;
            }
        }
        return total;
    }

    // Հաշվել ֆայլում բոլոր բառերի քանակը։
    public int countWords(String path) throws IOException {
        int wordsQuantity = 0;
        boolean insideWord = false;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                if (Character.isLetterOrDigit((char) c)) {
                    if (!insideWord) {
                        wordsQuantity++;
                        insideWord = true;
                    }
                } else {
                    insideWord = false;
                }
            }
        }
        return wordsQuantity;
    }

    // Հաշվել ֆայլում բոլոր սիմվոլների քանակը՝
    // ներառյալ բացատները և տողադարձերը։
    public int countCharacters(String path) throws IOException {
        int charactersQuantity = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                charactersQuantity++;
            }
        }
        return charactersQuantity;
    }

    // Հաշվել ֆայլում տողերի քանակը։
    public int countLines(String path) throws IOException {
        int lineQuantity = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            while (bufferedReader.readLine() != null) {
                lineQuantity++;
            }
        }
        return lineQuantity;
    }
    // Հաշվել տրված բառի հանդիպումների քանակը։
    // Մեծատառերն ու փոքրատառերը տարբերություն չպետք է ունենան։
    public int countWordOccurrences(String path, String word) throws IOException {
        int repeatCount = 0;
        String currentWord = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                if (Character.isLetterOrDigit((char) c)) {
                    currentWord = currentWord + (char) c;
                } else {
                    if (currentWord.equalsIgnoreCase(word)) {
                        repeatCount++;
                    }
                    currentWord = "";
                }
            }
        }
        if (currentWord.equalsIgnoreCase(word)) {
            repeatCount++;
        }
        return repeatCount;
    }
    // Գտնել և վերադարձնել ֆայլի ամենաերկար բառը։
    // Եթե ֆայլը դատարկ է, վերադարձնել դատարկ String։
    public String findLongestWord(String path) throws IOException {
        String theLongestWord = "";
        String currentWord = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int c;
            while ((c = bufferedReader.read()) != -1) {
                if (Character.isLetterOrDigit((char) c)) {
                    currentWord = currentWord + (char) c;
                } else {
                    if (currentWord.length() > theLongestWord.length()) {
                        theLongestWord = currentWord;
                    }
                    currentWord = "";
                }
            }
        }
        if (currentWord.length() > theLongestWord.length()) {
            theLongestWord = currentWord;
        }
        return theLongestWord;
    }

    // Հաշվել ֆայլում տրված սիմվոլի հանդիպումների քանակը։
    public int countCharacter(String path, char c) throws IOException {
        int repeatCharacterCount = 0;
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            int character;
            while ((character = bufferedReader.read()) != -1) {
                if ((char) character == c) {
                    repeatCharacterCount++;
                }
            }
        }
        return repeatCharacterCount;
    }

    // Գտնել ֆայլում ամենաերկար տողը և վերադարձնել այն։
    public String findLongestLine(String path) throws IOException {
        String theLongestLine = "";
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = bufferedReader.readLine()) != null) {
                if (line.length() > theLongestLine.length()) {
                    theLongestLine = line;
                }
            }
        }
        return theLongestLine;
    }

//    Bonus 1 — countSentences(String path)
//    Հաշվել ֆայլում նախադասությունների քանակը։

    public int countSentences(String path) throws IOException {
        int sentencesQuantity = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            int c;

            while ((c = reader.read()) != -1) {
                if (c == '.' || c == '!' || c == '?') {
                    sentencesQuantity++;
                }
            }
        }

        return sentencesQuantity;
    }

//    Bonus 2 — replaceWord(String path, String oldWord, String newWord)
//    Կարդալ ֆայլը և տրված բառի բոլոր ամբողջական հանդիպումները փոխարինել նոր բառով։
    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        String text = readFile(path);
        return text.replaceAll("\\b" + oldWord + "\\b", newWord);
    }

//    Bonus 3 — writeAnalysisToFile(String path, String outputPath)
//    Ստեղծել նոր .txt ֆայլ, որի մեջ պետք է գրել վերլուծության արդյունքները՝
    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        try (FileWriter writer = new FileWriter(outputPath)) {
            writer.write("File Analysis Report\n\n");
            writer.write("Total words: " + countWords(path) + "\n");
            writer.write("Total characters: " + countCharacters(path) + "\n");
            writer.write("Total lines: " + countLines(path) + "\n");
            writer.write("Longest word: " + findLongestWord(path) + "\n");
            writer.write("Longest line: " + findLongestLine(path) + "\n");
        }
    }
}

