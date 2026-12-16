package com.deisekinsk.fortune_cookie.service;

import com.deisekinsk.fortune_cookie.model.Sentence;
import com.deisekinsk.fortune_cookie.repository.SentenceRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Bussines rules
 */

@Service
public class SentenceService {

    private final SentenceRepository sentenceRepository;

    public SentenceService(SentenceRepository sentenceRepository) {
        this.sentenceRepository = sentenceRepository;
    }

    public Sentence getRandomSentence() {
        return sentenceRepository.getRandomSentence();
    }

    public Optional<Sentence> getSentenceById(int id) {
        return sentenceRepository.findById(id);
    }
}
