package com.example.notes;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final List<Note> notes = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @GetMapping
    public List<Note> getAllNotes() {
        return notes;
    }

    @GetMapping("/{id}")
    public ResponseEntity<Note> getNote(@PathVariable Long id) {
        return notes.stream()
                .filter(note -> note.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Note> createNote(@RequestBody Note note) {
        if (note.getTitle() == null || note.getTitle().isBlank()
                || note.getContent() == null || note.getContent().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Note newNote = new Note(
                idGenerator.getAndIncrement(),
                note.getTitle().trim(),
                note.getContent().trim()
        );

        notes.add(newNote);
        return ResponseEntity.status(HttpStatus.CREATED).body(newNote);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Note> updateNote(
            @PathVariable Long id,
            @RequestBody Note updatedNote) {

        if (updatedNote.getTitle() == null || updatedNote.getTitle().isBlank()
                || updatedNote.getContent() == null || updatedNote.getContent().isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        for (Note note : notes) {
            if (note.getId().equals(id)) {
                note.setTitle(updatedNote.getTitle().trim());
                note.setContent(updatedNote.getContent().trim());
                return ResponseEntity.ok(note);
            }
        }

        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteNote(@PathVariable Long id) {
        boolean removed = notes.removeIf(note -> note.getId().equals(id));

        return removed
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
