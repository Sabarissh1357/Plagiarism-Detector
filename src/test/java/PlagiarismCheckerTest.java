import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

public class PlagiarismCheckerTest {

    @Test
    void testExactMatch() {
        assertTrue(PlagiarismChecker.isPlagiarized(
                "Java programming",
                "Java programming",
                0.9
        ));
    }

    @Test
    void testSimilarText() {
        assertTrue(PlagiarismChecker.isPlagiarized(
                "Java is powerful",
                "Java is very powerful",
                0.5
        ));
    }

    @Test
    void testDifferentText() {
        assertFalse(PlagiarismChecker.isPlagiarized(
                "Java",
                "Python",
                0.5
        ));
    }

    @Test
    void testThreshold() {
        assertFalse(PlagiarismChecker.isPlagiarized(
                "Java programming",
                "Java programming language",
                0.9
        ));
    }
}