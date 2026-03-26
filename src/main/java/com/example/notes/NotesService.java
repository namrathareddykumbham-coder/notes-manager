package com.example.notes;

import java.util.ArrayList;
import java.util.List;

public class NotesService {
    private List<Note> notes = new ArrayList<>();
    private int nextId = 1;

    public Note addNote(String title, String content) {
        Note note = new Note(nextId++, title, content);
        notes.add(note);
        return note;
    }

    public boolean editNote(int id, String newTitle, String newContent) {
        for (Note note : notes) {
            if (note.getId() == id) {
                note.setTitle(newTitle);
                note.setContent(newContent);
                return true;
            }
        }
        return false;
    }

    public boolean deleteNote(int id) {
        return notes.removeIf(note -> note.getId() == id);
    }

    public List<Note> listNotes() {
        return new ArrayList<>(notes);
    }
}
