import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class PalindromeCheckerTest {

    @Test
    @DisplayName("Should return true for valid palindromes")
    void testValidPalindromes() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.isPalindrome("radar"));
        assertTrue(checker.isPalindrome("A man, a plan, a canal, Panama"));
        assertTrue(checker.isPalindrome("No 'x' in Nixon"));
        assertTrue(checker.isPalindrome("12321"));
    }

    @Test
    @DisplayName("Should return false for non-palindromes")
    void testInvalidPalindromes() {
        PalindromeChecker checker = new PalindromeChecker();
        assertFalse(checker.isPalindrome("hello"));
        assertFalse(checker.isPalindrome("openai"));
        assertFalse(checker.isPalindrome("Java programming"));
    }

    @Test
    @DisplayName("Should handle edge cases properly")
    void testEdgeCases() {
        PalindromeChecker checker = new PalindromeChecker();
        assertTrue(checker.isPalindrome(""));
        assertTrue(checker.isPalindrome("a"));
        assertFalse(checker.isPalindrome(null));
    }
}
