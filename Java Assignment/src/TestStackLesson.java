import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import java.util.Stack;


public class TestStackLesson {
    Stack<Integer> stack = new Stack<>();

    @Test
    void testAddElementToStack() {
        assertEquals(StackLesson.addToStack(stack, 42), 42);
        assertEquals(StackLesson.addToStack(stack, 56), 56);
    }

    @Test
    void testRemoveElementToStack() {
        StackLesson.addToStack(stack, 42);
        StackLesson.addToStack(stack, 56);
        assertEquals(StackLesson.removeFromStack(stack), 56);
    }

    @Test
    void testIfIsStackEmptyReturnsFalseForNonEmptyStack() {
        StackLesson.addToStack(stack, 42);
        assertFalse(StackLesson.isStackEmpty(stack));
    }

    @Test
    void testRemoveElementToStackTwo() {
        assertEquals(StackLesson.removeFromStack(stack), 56);
    }
    @Test
    void testIfIsStackEmptyReturnsTrueForEmptyStack() {
        assertTrue(StackLesson.isStackEmpty(stack));
    }
}