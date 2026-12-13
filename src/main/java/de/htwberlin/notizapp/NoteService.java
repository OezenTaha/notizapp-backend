package de.htwberlin.notizapp;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {

    private final NoteRepository repository;

    public NoteService(NoteRepository repository) {
        this.repository = repository;
    }

    public List<Note> getAll() {
        return repository.findAllByOrderByCreatedAtDesc();
    }

    public Optional<Note> get(Long id) {
        return repository.findById(id);
    }

    public Note save(Note note) {
        note.setId(null); // id vergibt die Datenbank
        return repository.save(note);
    }
}
