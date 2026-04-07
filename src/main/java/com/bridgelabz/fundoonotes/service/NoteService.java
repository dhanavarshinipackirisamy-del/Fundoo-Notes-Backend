package com.bridgelabz.fundoonotes.service;

import com.bridgelabz.fundoonotes.dto.NoteRequestDto;
import com.bridgelabz.fundoonotes.dto.NoteResponseDto;

import java.util.List;

public interface NoteService {

    NoteResponseDto createNote(Long userId, NoteRequestDto dto);

    List<NoteResponseDto> getAllNotes(Long userId);

    // ✏️ UPDATE
    NoteResponseDto updateNote(Long userId, Long noteId, NoteRequestDto dto);

    // 🗑️ DELETE
    void deleteNote(Long userId, Long noteId);
}