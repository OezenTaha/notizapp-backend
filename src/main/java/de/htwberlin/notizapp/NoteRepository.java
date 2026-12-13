package de.htwberlin.notizapp;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface NoteRepository extends CrudRepository<Note, Long> {

    // Neueste Notizen zuerst – Spring Data erzeugt die SQL-Abfrage aus dem Methodennamen
    List<Note> findAllByOrderByCreatedAtDesc();
}
