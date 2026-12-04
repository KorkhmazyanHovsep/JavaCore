package fileanalyzer;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class FileAnalyzer {

    public String readFile(String path) throws IOException {
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            boolean firstLine = true;
            while ((line = reader.readLine()) != null) {
                if (!firstLine) {
                    content.append(System.lineSeparator());
                }
                content.append(line);
                firstLine = false;
            }
        }
        return content.toString();
    }

    public int countWords(String path) throws IOException {
        String content = readFile(path);
        if (content.isEmpty()) {
            return 0;
        }
        String[] tokens = content.split("\\s+");
        int count = 0;
        for (String token : tokens) {
            String cleaned = cleanWord(token);
            if (!cleaned.isEmpty()) {
                count++;
            }
        }
        return count;
    }

    public int countCharacters(String path) throws IOException {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = reader.read()) != -1) {
                count++;
            }
        }
        return count;
    }

    public int countLines(String path) throws IOException {
        int lines = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            while (reader.readLine() != null) {
                lines++;
            }
        }
        return lines;
    }

    public int countWordOccurrences(String path, String word) throws IOException {
        if (word == null || word.isEmpty()) {
            return 0;
        }
        String content = readFile(path);
        if (content.isEmpty()) {
            return 0;
        }
        String target = cleanWord(word).toLowerCase();
        if (target.isEmpty()) {
            return 0;
        }
        String[] tokens = content.split("\\s+");
        int count = 0;
        for (String token : tokens) {
            String cleaned = cleanWord(token).toLowerCase();
            if (cleaned.equals(target)) {
                count++;
            }
        }
        return count;
    }

    public String findLongestWord(String path) throws IOException {
        String content = readFile(path);
        if (content.isEmpty()) {
            return "";
        }
        String[] tokens = content.split("\\s+");
        String longest = "";
        for (String token : tokens) {
            String cleaned = cleanWord(token);
            if (cleaned.length() > longest.length()) {
                longest = cleaned;
            }
        }
        return longest;
    }

    public int countCharacter(String path, char c) throws IOException {
        int count = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            int ch;
            while ((ch = reader.read()) != -1) {
                if ((char) ch == c) {
                    count++;
                }
            }
        }
        return count;
    }

    public String findLongestLine(String path) throws IOException {
        String longestLine = "";
        boolean hasLine = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!hasLine || line.length() > longestLine.length()) {
                    longestLine = line;
                    hasLine = true;
                }
            }
        }
        return longestLine;
    }

    public int countSentences(String path) throws IOException {
        String content = readFile(path);
        if (content.isEmpty()) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (ch == '.' || ch == '!' || ch == '?') {
                count++;
            }
        }
        return count;
    }

    public String replaceWord(String path, String oldWord, String newWord) throws IOException {
        String content = readFile(path);
        if (content.isEmpty() || oldWord == null || oldWord.isEmpty()) {
            return content;
        }
        StringBuilder result = new StringBuilder();
        StringBuilder currentToken = new StringBuilder();

        for (int i = 0; i < content.length(); i++) {
            char ch = content.charAt(i);
            if (Character.isLetterOrDigit(ch) || ch == '_') {
                currentToken.append(ch);
            } else {
                appendReplacedToken(result, currentToken.toString(), oldWord, newWord);
                currentToken.setLength(0);
                result.append(ch);
            }
        }
        appendReplacedToken(result, currentToken.toString(), oldWord, newWord);

        return result.toString();
    }

    public void writeAnalysisToFile(String path, String outputPath) throws IOException {
        int totalWords = countWords(path);
        int totalCharacters = countCharacters(path);
        int totalLines = countLines(path);
        String longestWord = findLongestWord(path);
        String longestLine = findLongestLine(path);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {
            writer.write("File Analysis Report");
            writer.newLine();
            writer.write("Total words: " + totalWords);
            writer.newLine();
            writer.write("Total characters: " + totalCharacters);
            writer.newLine();
            writer.write("Total lines: " + totalLines);
            writer.newLine();
            writer.write("Longest word: " + longestWord);
            writer.newLine();
            writer.write("Longest line: " + longestLine);
            writer.newLine();
        }
    }

    private String cleanWord(String token) {
        int start = 0;
        int end = token.length();
        while (start < end && !Character.isLetterOrDigit(token.charAt(start))) {
            start++;
        }
        while (end > start && !Character.isLetterOrDigit(token.charAt(end - 1))) {
            end--;
        }
        return token.substring(start, end);
    }

    private void appendReplacedToken(StringBuilder out, String token, String oldWord, String newWord) {
        if (token.isEmpty()) {
            return;
        }
        if (token.equals(oldWord)) {
            out.append(newWord);
        } else {
            out.append(token);
        }
    }
}