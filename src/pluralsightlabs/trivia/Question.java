package pluralsightlabs.trivia;

import java.util.List;

/**
 * Represents a single trivia question with multiple-choice answers.
 * This class encapsulates all the information needed for a trivia question,
 * including the question text, category, difficulty level, possible answers,
 * and the index of the correct answer.
 */
public class Question {
  // The actual question text to be presented
  private String text;
  
  // The category this question belongs to (e.g., "History", "Science", etc.)
  private String category;
  
  // Difficulty rating of the question (higher numbers indicate harder questions)
  private int difficulty;
  
  // List of all possible answers for this question
  private List<String> possibleAnswers;
  
  // Zero-based index indicating which answer in possibleAnswers is correct
  private int correctAnswerIndex;

  /**
   * Constructs a new Question with all required fields.
   * 
   * @param text The actual question text
   * @param category The category the question belongs to
   * @param difficulty The difficulty rating of the question
   * @param possibleAnswers List of possible answers to choose from
   * @param correctAnswerIndex Index (0-based) of the correct answer in the possibleAnswers list
   */
  public Question(String text, String category, int difficulty,
      List<String> possibleAnswers, int correctAnswerIndex) {
    this.text = text;
    this.category = category;
    this.difficulty = difficulty;
    this.possibleAnswers = possibleAnswers;
    this.correctAnswerIndex = correctAnswerIndex;
  }

  /**
   * Returns the question text.
   * @return The text of the question
   */
  public String getText() {
    return text;
  }

  /**
   * Returns the question's category.
   * @return The category of the question
   */
  public String getCategory() {
    return category;
  }

  /**
   * Returns the difficulty rating of the question.
   * @return The difficulty level as an integer
   */
  public int getDifficulty() {
    return difficulty;
  }

  /**
   * Returns the list of possible answers.
   * @return List of all possible answers for this question
   */
  public List<String> getPossibleAnswers() {
    return possibleAnswers;
  }

  /**
   * Returns the index of the correct answer.
   * @return Zero-based index of the correct answer in the possibleAnswers list
   */
  public int getCorrectAnswerIndex() {
    return correctAnswerIndex;
  }

  /**
   * Provides a string representation of the Question object.
   * Formats all fields in a readable, multi-line format.
   * 
   * @return Formatted string containing all question information
   */
  @Override
  public String toString() {
    return "Question{" +
      "\ntext='" + text + '\'' +
      ",\n category='" + category + '\'' +
      ",\n difficulty=" + difficulty +
      ",\n possibleAnswers=" + possibleAnswers +
      ",\n correctAnswerIndex=" + correctAnswerIndex +
      "\n}";
  }
}

