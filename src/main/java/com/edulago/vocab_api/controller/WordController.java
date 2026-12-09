package com.edulago.vocab_api.controller;


import com.edulago.vocab_api.dto.WordResponse;
import com.edulago.vocab_api.service.WordService;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("word")
@RequiredArgsConstructor
public class WordController {

    private final WordService service;

    @GetMapping
    public ResponseEntity<List<WordResponse>> getWords() {
        List<WordResponse> words = service.findRandom(5).stream()
                .map(WordResponse::from)
                .toList();
        return ResponseEntity.ok(words);
    }
}
