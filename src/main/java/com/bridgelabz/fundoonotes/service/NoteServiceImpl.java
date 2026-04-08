package com.bridgelabz.fundoonotes.service.impl;

import com.bridgelabz.fundoonotes.entity.Note;
import com.bridgelabz.fundoonotes.repository.NoteRepository;
import com.bridgelabz.fundoonotes.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.*;
import org.springframework.stereotype.Service;

@Service
public class NoteServiceImpl implements NoteService {

    @Autowired
    private NoteRepository noteRepository;

    // CREATE
    @Override
    public Note createNote(Note note) {
        return noteRepository.save(note);
    }

    // GET (CACHE)
    @Override
    @Cacheable(value = "notes", key = "#id")
    public Note getNoteById(Long id) {
        System.out.println("Fetching from DB...");
        return noteRepository.findById(id).orElse(null);
    }

    // UPDATE (CACHE UPDATE)
    @Override
    @CachePut(value = "notes", key = "#id")
    public Note updateNote(Long id, Note note) {
        note.setId(id);
        return noteRepository.save(note);
    }

    // DELETE (CACHE REMOVE)
    @Override
    @CacheEvict(value = "notes", key = "#id")
    public String deleteNote(Long id) {
        noteRepository.deleteById(id);
        return "Deleted successfully";
    }
}