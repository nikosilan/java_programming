import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {
    private StringManipulator manipulator;

    @BeforeEach
    void setUp() {
        manipulator = new StringManipulator();
    }

    @Test
    void concatenateStrings() {
        assertEquals("HelloWorld", manipulator.concatenate("Hello", "World"));
        assertEquals("Hello World", manipulator.concatenate("Hello ", "World"));
    }

    @Test
    void findStringLength() {
        assertEquals(5, manipulator.findLength("Hello"));
        assertEquals(0, manipulator.findLength(""));
    }

    @Test
    void convertToUpperCase() {
        assertEquals("HELLO WORLD", manipulator.convertToUpperCase("Hello World"));
    }

    @Test
    void convertToLowerCase() {
        assertEquals("hello world", manipulator.convertToLowerCase("Hello World"));
    }

    @Test
    void containsSubstring() {
        assertTrue(manipulator.containsSubstring("Hello World", "World"));
        assertFalse(manipulator.containsSubstring("Hello World", "Java"));
        assertTrue(manipulator.containsSubstring("Hello", ""));
    }
}
