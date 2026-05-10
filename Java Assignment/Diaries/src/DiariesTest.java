import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiariesTest {
    Diaries diaries = new Diaries();


    @Test
    public void testThatDiaryCanBeAdded() {
        diaries.add("john", "1234");
        assertEquals(1, diaries.getDiaries().size());
    }

    @Test
    public void testThatDiaryCanBeFoundByUsername() {
        diaries.add("john", "1234");
        Diary foundDiary = diaries.findByUsername("john");

        assertNotNull(foundDiary);
        assertEquals("john", foundDiary.getUsername());
    }

    @Test
    public void testThatDiaryCanBeDeleted() {
        diaries.add("john", "1234");
        diaries.delete("john", "1234");

        assertEquals(0, diaries.getDiaries().size());
    }

    @Test
    public void testThatWrongPasswordDoesNotDeleteDiary() {
        diaries.add("john", "1234");
        diaries.delete("john", "0000");

        assertEquals(1, diaries.getDiaries().size());
    }
}