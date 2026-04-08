package com.bridgelabz.fundoonotes.controller;

import com.bridgelabz.fundoonotes.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/message")
public class MessageController {

    @Autowired
    private MessageService messageService;

    @PostMapping
    public String send(@RequestParam String msg) {
        messageService.sendMessage(msg);
        return "Message sent successfully!";
    }
}