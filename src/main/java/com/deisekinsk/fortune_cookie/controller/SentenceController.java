package com.deisekinsk.fortune_cookie.controller;


import com.deisekinsk.fortune_cookie.model.Sentence;
import com.deisekinsk.fortune_cookie.service.SentenceService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/sentences")
@CrossOrigin(origins = "*")
public class SentenceController {
    private final SentenceService sentenceService;

    public SentenceController(SentenceService sentenceService){
        this.sentenceService = sentenceService;
    }

    /**
     * Retorna uma frase aleatória da base de dados.
     * Endpoint: {@code GET /api/sentences/random}
     */
    @GetMapping("/random")
    public ResponseEntity<Sentence> getRandomSentence(){
        return  ResponseEntity.ok(sentenceService.getRandomSentence());
    }

    /**
     * Busca uma frase específica pelo seu identificador único.
     * Endpoint: {@code GET /api/sentences/{id}}
     */
     @GetMapping("/{id}")
        public ResponseEntity<Sentence> getSentenceById(
                @PathVariable int id) {
            return sentenceService.getSentenceById(id)
                    .map(ResponseEntity::ok)
                    .orElseGet(() -> ResponseEntity.notFound().build());
        }
}
