package com.bridgelabz.fundoonotes.controller;

import com.bridgelabz.fundoonotes.entity.Note;
import com.bridgelabz.fundoonotes.service.NoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/notes")
public class NoteController {

    @Autowired
    private NoteService noteService;

    // CREATE
    @PostMapping
    public Note create(@RequestBody Note note) {
        return noteService.createNote(note);
    }

    // GET
    @GetMapping("/{id}")
    public Note get(@PathVariable Long id) {
        return noteService.getNoteById(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Note update(@PathVariable Long id, @RequestBody Note note) {
        return noteService.updateNote(id, note);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return noteService.deleteNote(id);
    }
}