package com.bridgelabz.fundoonotes.service;

import com.bridgelabz.fundoonotes.dto.NoteRequestDto;
import com.bridgelabz.fundoonotes.dto.NoteResponseDto;
import com.bridgelabz.fundoonotes.entity.Note;
import com.bridgelabz.fundoonotes.entity.User;
import com.bridgelabz.fundoonotes.repository.NoteRepository;
import com.bridgelabz.fundoonotes.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class NoteServiceImpl implements NoteService {

    private final NoteRepository noteRepository;
    private final UserRepository userRepository;

    public NoteServiceImpl(NoteRepository noteRepository,
                           UserRepository userRepository) {
        this.noteRepository = noteRepository;
        this.userRepository = userRepository;
    }

    // 🔹 CREATE
    @Override
    public NoteResponseDto createNote(Long userId, NoteRequestDto dto) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Note note = new Note();
        note.setTitle(dto.getTitle());
        note.setDescription(dto.getDescription());
        note.setUser(user);

        Note saved = noteRepository.save(note);

        return new NoteResponseDto(
                saved.getId(),
                saved.getTitle(),
                saved.getDescription()
        );
    }

    // 🔹 GET ALL
    @Override
    public List<NoteResponseDto> getAllNotes(Long userId) {

        List<Note> notes = noteRepository.findByUserId(userId);

        return notes.stream()
                .map(n -> new NoteResponseDto(
                        n.getId(),
                        n.getTitle(),
                        n.getDescription()))
                .collect(Collectors.toList());
    }

    // ✏️ UPDATE
    @Override
    public NoteResponseDto updateNote(Long userId, Long noteId, NoteRequestDto dto) {

        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        // 🔒 check ownership
        if (!note.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        note.setTitle(dto.getTitle());
        note.setDescription(dto.getDescription());

        Note updated = noteRepository.save(note);

        return new NoteResponseDto(
                updated.getId(),
                updated.getTitle(),
                updated.getDescription()
        );
    }

    // 🗑️ DELETE
    @Override
    public void deleteNote(Long userId, Long noteId) {

        Note note = noteRepository.findById(noteId)
                .orElseThrow(() -> new RuntimeException("Note not found"));

        if (!note.getUser().getId().equals(userId)) {
            throw new RuntimeException("Unauthorized");
        }

        noteRepository.delete(note);
    }
}