import Exceptions.IncorrectPasswordException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class DiaryTest {
    Diary diary = new Diary("john", "1234");

    @Test
    public void testThatDiaryIsCreatedAndLocked() {
        assertNotNull(diary);
        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatDiaryCanBeUnlockedWithCorrectPassword() {
        diary.unlockDiary("1234");
        assertFalse(diary.isLocked());
    }

    @Test
    public void testThatDiaryThrowsExceptionWithWrongPassword() {
        assertThrows(IncorrectPasswordException.class, () -> {
            diary.unlockDiary("1233");
        });
    }

    @Test
    public void testThatDiaryCanBeLockedAgain() {
        diary.unlockDiary("1234");
        diary.lockDiary();

        assertTrue(diary.isLocked());
    }

    @Test
    public void testThatEntryCanBeCreated() {
        diary.unlockDiary("1234");
        diary.createEntry("First Entry", "This is my first note");

        assertEquals(1, diary.getEntries().size());
    }

    @Test
    public void testThatEntryCanBeFoundById() {
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");

        Entry foundEntry = diary.findEntryById(1);

        assertEquals("Title", foundEntry.getTitle());
    }

    @Test
    public void testThatEntryCanBeUpdated() {
        diary.unlockDiary("1234");

        diary.createEntry("Title", "Body");
        diary.updateEntry(1, "New Title", "New Body");

        Entry updatedEntry = diary.findEntryById(1);

        assertEquals("New Title", updatedEntry.getTitle());
        assertEquals("New Body", updatedEntry.getBody());
    }

    @Test
    public void testThatEntryCanBeDeleted() {
        diary.unlockDiary("1234");
        diary.createEntry("Title", "Body");
        diary.deleteEntry(1);

        assertEquals(0, diary.getEntries().size());
    }
}