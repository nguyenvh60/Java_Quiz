import org.example.model.Question;
import org.example.model.Quiz;
import org.example.model.QuizResult;
import org.example.service.QuizServicee;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
public class QuizServiceTest {

    private Quiz createQuiz() {
        Question q1 = new Question(
                "2 + 2 = ?",
                List.of("3", "4", "5"),
                1,
                "2 + 2 = 4",
                "Basic"
        );

        Question q2 = new Question(
                "Java la gi?",
                List.of("Ngon ngu lap trinh", "Trinh duyet"),
                0,
                "Java la mot ngon ngu lap trinh.",
                "Java"
        );

        return new Quiz("Test Quiz", List.of(q1, q2));
    }

    @Test
    void shouldCalculateAllCorrectAnswers() {
        QuizServicee service = new QuizServicee();

        QuizResult result = service.evaluate(
                createQuiz(),
                List.of(1, 0)
        );

        assertEquals(2, result.getCorrectAnswers());
        assertEquals(0, result.getWrongAnswers());
        assertEquals(100.0, result.getPercentage(), 0.001);
    }

    @Test
    void shouldCalculatePartiallyCorrectAnswers() {
        QuizServicee service = new QuizServicee();

        QuizResult result = service.evaluate(
                createQuiz(),
                List.of(1, 1)
        );

        assertEquals(1, result.getCorrectAnswers());
        assertEquals(1, result.getWrongAnswers());
        assertEquals(50.0, result.getPercentage(), 0.001);
    }

    @Test
    void shouldRejectWrongNumberOfAnswers() {
        QuizServicee service = new QuizServicee();

        assertThrows(
                IllegalArgumentException.class,
                () -> service.evaluate(createQuiz(), List.of(1))
        );
    }
}
