package com.example.notes;

import org.junit.Test;
import static org.junit.Assert.*;
import java.util.List;

public class NotesServiceTest {

    @Test
    public void testAddNote() {
        NotesService service = new NotesService();
        Note note = service.addNote("Test Title", "Test Content");
        assertNotNull(note);
        assertEquals("Test Title", note.getTitle());
        assertEquals("Test Content", note.getContent());
        assertEquals(1, service.listNotes().size());
    }

    @Test
    public void testEditNote() {
        NotesService service = new NotesService();
        Note note = service.addNote("Old Title", "Old Content");
        boolean result = service.editNote(note.getId(), "New Title", "New Content");
        assertTrue(result);

        Note updated = service.listNotes().get(0);
        assertEquals("New Title", updated.getTitle());
        assertEquals("New Content", updated.getContent());
    }

    @Test
    public void testDeleteNote() {
        NotesService service = new NotesService();
        Note note = service.addNote("Title", "Content");
        boolean deleted = service.deleteNote(note.getId());
        assertTrue(deleted);
        assertEquals(0, service.listNotes().size());
    }

    @Test
    public void testListNotes() {
        NotesService service = new NotesService();
        service.addNote("Note1", "Content1");
        service.addNote("Note2", "Content2");
        List<Note> notes = service.listNotes();
        assertEquals(2, notes.size());
    }
}
