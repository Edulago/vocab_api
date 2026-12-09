package com.edulago.vocab_api.service;

import com.edulago.vocab_api.model.Word;
import com.edulago.vocab_api.repository.WordRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WordService {

    private final WordRepository repository;

    public List<Word> findRandom(int count) {
        List<Word> shuffled = new ArrayList<>(repository.findAll());
        Collections.shuffle(shuffled);
        return shuffled.stream()
                .limit(count)
                .toList();
    }
}
