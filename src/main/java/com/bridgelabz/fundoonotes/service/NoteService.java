package com.bridgelabz.fundoonotes.service;

import com.bridgelabz.fundoonotes.entity.Note;

public interface NoteService {

    Note createNote(Note note);

    Note getNoteById(Long id);

    Note updateNote(Long id, Note note);

    String deleteNote(Long id);
}