import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TestPersonsProblems {

    Person james = new Person ("James");

    @Test
    void testAddingProblemToPerson() {
        Problem loan = new Problem("Loan", Type.FINANCIAL);
        assertArrayEquals(new Problem[]{loan}, james.addProblem(loan).toArray());
    }

    @Test
    void testSolvingPersonsProblem() {
        Problem exam = new Problem("Exam", Type.EDUCATION);
        Problem overTime = new Problem("Over Time", Type.BUSSINESS);
        Problem buggerQueen = new Problem("Bugs", Type.TECHNICAL);

        james.addProblem(exam);
        james.addProblem(overTime);
        james.addProblem(buggerQueen);
        assertTrue(james.solveProblem("Exam"));
    }
    @Test
    void testRecountPersonsUnsolvedProblem() {
        Problem exam = new Problem("Exam", Type.EDUCATION);
        Problem overTime = new Problem("Over Time", Type.BUSSINESS);
        Problem buggerQueen = new Problem("Bugs", Type.TECHNICAL);
        james.addProblem(exam);
        james.addProblem(overTime);
        james.addProblem(buggerQueen);
        james.solveProblem("Exam");
        james.solveProblem("Loan");
        assertArrayEquals(new Problem[] {overTime, buggerQueen}, james.recountUnsolvedProblems().toArray());
    }

// MORE TESTS PLEASE
}