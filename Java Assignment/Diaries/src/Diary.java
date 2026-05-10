import Exceptions.IncorrectPasswordException;
import Exceptions.InvalidIDException;
import Exceptions.LockedDiaryException;

import java.util.ArrayList;
import java.util.List;

public class Diary {
    private String username;
    private String password;
    private boolean isLocked= true;
    private List<Entry> entries;

    public Diary(String username, String password) {
        this.username = username;
        this.password = password;
        this.entries = new ArrayList<>();
    }


    public void unlockDiary(String password) {
        if (this.password.equals(password)) isLocked = false;
        else throw new IncorrectPasswordException("Incorrect password");
    }

    public void lockDiary() {
        isLocked = true;
    }

    public boolean isLocked() {
        return isLocked;
    }


    public void createEntry(String title, String body) {
        if (isLocked) throw new LockedDiaryException("Diary is locked");

        int id = entries.size() + 1;
        entries.add(new Entry(id, title, body));
    }


    public void deleteEntry(int id) {
        if (isLocked) throw new LockedDiaryException("Diary is locked");

        Entry entry = findEntryById(id);
        if (entry != null) entries.remove(entry);
        else throw new InvalidIDException("Invalid id");

    }

    public Entry findEntryById(int id) {
        for (Entry entry : entries) if (entry.getId() == id) return entry;
        return null;
    }

    public void updateEntry(int id, String newTitle, String newBody) {
        if (isLocked) throw new LockedDiaryException("Diary is locked");

        Entry entry = findEntryById(id);
        if (entry != null) {
            entry.setTitle(newTitle);
            entry.setBody(newBody);
        }
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public List<Entry> getEntries() {
        return entries;
    }
}