package pluralsightlabs.trivia;

import java.util.Arrays;

/**
 * Main class for demonstrating the TriviaAnalyzer functionality.
 * This class serves as an entry point to showcase how to:
 * - Create and populate a TriviaAnalyzer instance
 * - Add sample questions to the analyzer
 * - Demonstrate various analysis methods available in TriviaAnalyzer
 */
public class Main {
  public static void main(String[] args) {
    TriviaAnalyzer analyzer = new TriviaAnalyzer();

    // Adding some sample questions
    analyzer.addQuestion(new Question(
        "Which planet is known as the Red Planet?",
        "Science",
        2,
        Arrays.asList("Earth", "Mars", "Jupiter", "Saturn"),
        1
    ));
    analyzer.addQuestion(new Question(
        "Who was the first president of the United States?",
        "History",
        3,
        Arrays.asList("George Washington", "Abraham Lincoln", "Thomas Jefferson"),
        0
    ));
    analyzer.addQuestion(new Question(
        "Which city hosted the 2012 Summer Olympics?",
        "Sports",
        4,
        Arrays.asList("Beijing", "London", "Rio de Janeiro"),
        1
    ));
    analyzer.addQuestion(new Question(
        "What is the capital of Australia?",
        "Geography",
        5,
        Arrays.asList("Canberra", "Sydney", "Melbourne"),
        0
    ));
    // Duplicate category & text test (should be ignored if you coded duplication checks)
    analyzer.addQuestion(new Question(
        "Who was the first president of the United States?",
        "History",
        2,
        Arrays.asList("George Washington", "Someone Else"),
        0
    ));

    // Demonstrating the various methods
    System.out.println("=== All Categories (Imperative) ===");
    System.out.println(analyzer.getAllCategoriesSet());

    System.out.println("=== Question Count by Category (Imperative) ===");
    System.out.println(analyzer.getQuestionCountByCategoryMap());

    System.out.println("=== Filter by Category 'History' (Imperative) ===");
    System.out.println(analyzer.filterByCategoryImperative("History"));

    System.out.println("=== Filter by Category 'History' (Functional) ===");
    System.out.println(analyzer.filterByCategoryFunctional("History"));

    System.out.println("=== Mapped to Simple Format (Imperative) ===");
    analyzer.mapToSimpleFormatImperative().forEach(System.out::println);

    System.out.println("=== Mapped to Simple Format (Functional) ===");
    analyzer.mapToSimpleFormatFunctional().forEach(System.out::println);

    System.out.println("=== Total Difficulty (Imperative) ===");
    System.out.println(analyzer.getTotalDifficultyImperative());

    System.out.println("=== Total Difficulty (Functional) ===");
    System.out.println(analyzer.getTotalDifficultyFunctional());

    System.out.println("=== Toughest Question (Functional) ===");
    System.out.println(analyzer.getToughestQuestionFunctional());
  }
}
