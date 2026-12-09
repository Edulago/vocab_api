package com.edulago.vocab_api.dto;

import com.edulago.vocab_api.model.Word;

public record WordResponse(String word, String description, String useCase) {
    public static WordResponse from(Word word) {
        return new WordResponse(
                word.word(),
                word.description(),
                word.useCase()
        );
    }
}