package pluralsightlabs.trivia;

import java.util.*;
import java.util.stream.Collectors;

/**
 * Stores a list of questions and provides methods to analyze them,
 * demonstrating both imperative and functional (stream) approaches.
 */
public class TriviaAnalyzer {
  // List to store trivia questions
  private List<Question> questions = new ArrayList<>();

  /**
   * Adds a new question to the collection after validation.
   * Checks for null values, minimum answer count, and duplicates.
   * @param q The question to add
   */
  public void addQuestion(Question q) {
    if (q == null || q.getPossibleAnswers() == null || q.getPossibleAnswers().size() < 2) {
      // Invalid question, doing nothing for brevity
      return;
    }
    // TODO 2.1: Check for duplicates
    boolean exists = false;
    for (Question question: questions){
      if(question.getText().equalsIgnoreCase(q.getText()) && question.getCategory().equalsIgnoreCase(q.getCategory())){
        exists = true;
        break;
      }
    }
    if(!exists){
      questions.add(q);
    }
    
    // TODO 2.1: Add question to the question list
  }

  /**
   * Returns a Set of all unique categories present in the questions collection.
   * Uses imperative approach with a HashSet.
   * @return Set of category names
   */
  public Set<String> getAllCategoriesSet() {
    // TODO 3.1: Get all categories into a Set to automatically handle duplicates
    Set<String> categories = new HashSet<>();
    for(Question question: questions){
      categories.add(question.getCategory());
    }
    return categories;
  }

  /**
   * Counts how many questions exist for each category.
   * Uses imperative approach with a HashMap.
   * @return Map with category names as keys and question counts as values
   */
  public Map<String, Long> getQuestionCountByCategoryMap() {
    // TODO 4.1: Return a Map from category -> number of questions in that category
    Map<String,Long> categoryCount = new HashMap<>();
    for (Question question : questions) {
        String category = question.getCategory();
        long count = categoryCount.getOrDefault(category, 0L);
        categoryCount.put(category, count + 1L);
    }

    return categoryCount;
  }

  /**
   * Returns all questions in a specific category using imperative approach.
   * Case-insensitive category matching.
   * @param category The category to filter by
   * @return List of questions in the specified category
   */
  public List<Question> filterByCategoryImperative(String category) {
    // TODO 5.1: Return a list of questions in a specific category using a for loop
    List<Question> filteredQuestions = new ArrayList<>();
    for(Question question : questions){
      if(question.getCategory().equalsIgnoreCase(category)){
        filteredQuestions.add(question);
      }
    }
    return filteredQuestions;
  }

  /**
   * Returns all questions in a specific category using functional approach.
   * Same functionality as filterByCategoryImperative but uses streams.
   * @param category The category to filter by
   * @return List of questions in the specified category
   */
  public List<Question> filterByCategoryFunctional(String category) {
    // TODO 5.2: Return a list of questions in a specific category using a stream
    return questions.stream().filter(q -> q.getCategory().equalsIgnoreCase(category)).collect(Collectors.toList());
  }

  /**
   * Formats each question into a readable string using imperative approach.
   * Format: "Category (Difficulty N): Question Text"
   * @return List of formatted question strings
   */
  public List<String> mapToSimpleFormatImperative() {
    // TODO 6.1: Convert each Question to a "print-friendly" format using a for loop
    List<String> formattedQuestions = new ArrayList<>();
    for(Question q : questions){
    String formattedQuestion = String.format("%s (Difficulty %d): %s" , q.getCategory(),q.getDifficulty(),q.getText());
      formattedQuestions.add(formattedQuestion);
    }
    return formattedQuestions;
  }

  /**
   * Formats each question into a readable string using functional approach.
   * Same functionality as mapToSimpleFormatImperative but uses streams.
   * @return List of formatted question strings
   */
  public List<String> mapToSimpleFormatFunctional() {
    // TODO 6.2: Convert each Question to a "print-friendly" format using a stream
    List<String> printFriendly = questions.stream().map(q-> String.format("%s (Difficulty %d): %s" , q.getCategory(),q.getDifficulty(),q.getText())).collect(Collectors.toList());
    return printFriendly;
  }

  /**
   * Calculates the sum of difficulty levels for all questions using imperative approach.
   * @return Total difficulty sum
   */
  public int getTotalDifficultyImperative() {
    // TODO 7.1: Compute the total sum of difficulties
    int total = 0;
    for(Question q : questions){
      total += q.getDifficulty();
    }
    return total;
  }
  
  /**
   * Calculates the sum of difficulty levels for all questions using functional approach.
   * Uses stream reduction to sum difficulties.
   * @return Total difficulty sum
   */
  public int getTotalDifficultyFunctional() {
    // TODO 7.2: Compute the total sum of difficulties
    int result = questions.stream().map(Question::getDifficulty).reduce(0, (sum, difficulty) -> sum + difficulty);
    
    return result;
  }
  
  /**
   * Finds the question with the highest difficulty level using functional approach.
   * @return The question with highest difficulty, or null if no questions exist
   */
  public Question getToughestQuestionFunctional() {
    // TODO 8.1: Return the "toughest" question (highest difficulty)
    Question highestDifficulty = questions.stream().max(Comparator.comparingInt(Question::getDifficulty)).orElse(null);
    return highestDifficulty;
  }
}
