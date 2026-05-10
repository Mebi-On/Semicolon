import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


public class EntryTest {
    Entry entry = new Entry(1, "I hate Mondays", "Garfield");

    @Test
    public void TetsEntryCreation(){
        assertNotNull(entry);
    }

    @Test
    public void TestGetTitle(){
        assertEquals("I hate Mondays", entry.getTitle());
    }

    @Test
    public void TestGetBody(){
        assertEquals("Garfield", entry.getBody());
    }

    @Test
    public void TestGetDateCreated(){
        assertNotNull(entry.getDateCreated());
    }

    @Test
    public void TestSetTitle(){
        entry.setTitle("New Title");
        assertEquals("New Title", entry.getTitle());
    }

    @Test
    public void TestSetBody(){
        entry.setBody("New Body");
        assertEquals("New Body", entry.getBody());
    }
}
