package com.edulago.vocab_api.repository;

import com.edulago.vocab_api.model.Word;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class WordRepository {

    private final List<Word> words = List.of(
            new Word("itinerary", "A planned route for a journey", "Our itinerary includes Rome and Paris.", "B1", "TRAVEL"),
            new Word("layover", "A short stop between two flights.",
                             "We had a four-hour layover in Madrid.", "B1", "TRAVEL"),
            new Word("luggage", "The bags you carry when you travel.",
                             "Please don't leave your luggage unattended.", "A2", "TRAVEL"),
            new Word("deadline", "The latest time by which something must be done.",
                             "The deadline for the report is Friday.", "A2", "WORK"),
            new Word("colleague", "A person you work with.",
                             "My colleague helped me fix the bug.", "A2", "WORK"),
            new Word("feedback", "Comments about how well someone did something.",
                             "My manager gave me useful feedback on the project.", "B1", "WORK"),
            new Word("negotiate", "To discuss something to reach an agreement.",
                             "She negotiated a better salary.", "B2", "WORK"),
            new Word("grocery", "Food and other items bought at a supermarket.",
                             "I need to buy groceries after work.", "A2", "DAILY_LIFE"),
            new Word("chore", "A routine task, especially at home.",
                             "Washing the dishes is my least favorite chore.", "B1", "DAILY_LIFE"),
            new Word("commute", "The regular trip between home and work.",
                             "My commute takes forty minutes by bus.", "B1", "DAILY_LIFE")
    );

    public List<Word> findAll() {
        return words;
    }
}
