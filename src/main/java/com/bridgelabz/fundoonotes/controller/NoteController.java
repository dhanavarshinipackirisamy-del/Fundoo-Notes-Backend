package com.bridgelabz.fundoonotes.controller;

import com.bridgelabz.fundoonotes.dto.NoteRequestDto;
import com.bridgelabz.fundoonotes.dto.NoteResponseDto;
import com.bridgelabz.fundoonotes.service.NoteService;
import com.bridgelabz.fundoonotes.util.TokenUtil;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/notes")
public class NoteController {

    private final NoteService service;
    private final TokenUtil tokenUtil;

    public NoteController(NoteService service, TokenUtil tokenUtil) {
        this.service = service;
        this.tokenUtil = tokenUtil;
    }

    // 🔹 CREATE
    @PostMapping
    public NoteResponseDto createNote(
            @RequestHeader("Authorization") String token,
            @RequestBody NoteRequestDto dto) {

        Long userId = tokenUtil.decodeToken(token);
        return service.createNote(userId, dto);
    }

    // 🔹 GET ALL
    @GetMapping
    public List<NoteResponseDto> getAllNotes(
            @RequestHeader("Authorization") String token) {

        Long userId = tokenUtil.decodeToken(token);
        return service.getAllNotes(userId);
    }

    // ✏️ UPDATE
    @PutMapping("/{noteId}")
    public NoteResponseDto updateNote(
            @RequestHeader("Authorization") String token,
            @PathVariable Long noteId,
            @RequestBody NoteRequestDto dto) {

        Long userId = tokenUtil.decodeToken(token);
        return service.updateNote(userId, noteId, dto);
    }

    // 🗑️ DELETE
    @DeleteMapping("/{noteId}")
    public String deleteNote(
            @RequestHeader("Authorization") String token,
            @PathVariable Long noteId) {

        Long userId = tokenUtil.decodeToken(token);
        service.deleteNote(userId, noteId);

        return "Note deleted successfully";
    }
}