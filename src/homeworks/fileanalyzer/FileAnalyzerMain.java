package homeworks.fileanalyzer;

import java.io.IOException;

public class FileAnalyzerMain {

    public static void main(String[] args) {
        fileanalyzer.FileAnalyzer analyzer = new fileanalyzer.FileAnalyzer();
        String path = "sample.txt";
        String outputPath = "analysis_report.txt";

        try {
            String content = analyzer.readFile(path);
            int totalWords = analyzer.countWords(path);
            int totalCharacters = analyzer.countCharacters(path);
            int totalLines = analyzer.countLines(path);
            int javaOccurrences = analyzer.countWordOccurrences(path, "java");
            String longestWord = analyzer.findLongestWord(path);
            int aCount = analyzer.countCharacter(path, 'a');
            String longestLine = analyzer.findLongestLine(path);
            int sentenceCount = analyzer.countSentences(path);
            String replacedText = analyzer.replaceWord(path, "Java", "Kotlin");
            analyzer.writeAnalysisToFile(path, outputPath);

            System.out.println("File content:");
            System.out.println(content);
            System.out.println("Total words: " + totalWords);
            System.out.println("Total characters: " + totalCharacters);
            System.out.println("Total lines: " + totalLines);
            System.out.println("Word 'java' occurrences: " + javaOccurrences);
            System.out.println("Longest word: " + longestWord);
            System.out.println("Character 'a' count: " + aCount);
            System.out.println("Longest line: " + longestLine);
            System.out.println("Total sentences: " + sentenceCount);
            System.out.println("Replaced text:");
            System.out.println(replacedText);
            System.out.println("Report written to: " + outputPath);
        } catch (IOException e) {
            System.err.println("Error reading or writing file '" + path + "': " + e.getMessage());
        }

        String missingPath = "not_existing_file.txt";
        try {
            analyzer.countWords(missingPath);
        } catch (IOException e) {
            System.err.println("Expected error for missing file '" + missingPath + "': " + e.getMessage());
        }

        String emptyPath = "empty.txt";
        try {
            System.out.println("Empty file words: " + analyzer.countWords(emptyPath));
            System.out.println("Empty file lines: " + analyzer.countLines(emptyPath));
            System.out.println("Empty file longest word: '" + analyzer.findLongestWord(emptyPath) + "'");
        } catch (IOException e) {
            System.err.println("Error processing '" + emptyPath + "': " + e.getMessage());
        }
    }
}