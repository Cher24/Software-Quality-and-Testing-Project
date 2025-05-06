package web.service;

/**
 * MathQuestionService provides methods for basic math operations
 * like addition and subtraction. These are used in the quiz pages.
 */
public class MathQuestionService {

    /**
     * Performs addition for two numbers provided as Strings.
     * If input is invalid, it throws NumberFormatException.
     *
     * @param n1 First number as String
     * @param n2 Second number as String
     * @return Sum as double
     * @throws NumberFormatException if input is not a valid number
     */
    public static double q1Addition(String n1, String n2) throws NumberFormatException {
        double num1 = Double.parseDouble(n1); // May throw NumberFormatException
        double num2 = Double.parseDouble(n2); // May throw NumberFormatException
        return num1 + num2;
    }

    /**
     * Performs subtraction for two numbers provided as Strings.
     * If input is invalid, it throws NumberFormatException.
     *
     * @param n1 First number as String
     * @param n2 Second number as String
     * @return Difference as double
     * @throws NumberFormatException if input is not a valid number
     */
    public static double q2Subtraction(String n1, String n2) throws NumberFormatException {
        double num1 = Double.parseDouble(n1); // May throw NumberFormatException
        double num2 = Double.parseDouble(n2); // May throw NumberFormatException
        return num1 - num2;
    }
}
