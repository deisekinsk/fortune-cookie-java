package com.deisekinsk.fortune_cookie.repository;

import com.deisekinsk.fortune_cookie.model.Sentence;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Repository;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.json.JsonMapper;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Optional;

/**
 * Constrói uma nova instância de {@code SentenceRepository} e carrega as frases
 * a partir do arquivo de recursos {@code data/sentences.json}.
 *
 * @param jsonMapper O conversor JSON ({@link JsonMapper}) utilizado para desserializar
 *                     o conteúdo do arquivo em uma lista de objetos {@link Sentence}.
 * @throws IOException Caso ocorra algum erro de leitura ou o arquivo {@code data/sentences.json}
 *                     não seja encontrado no classpath.
 */

@Repository
public class SentenceRepository {

    private final List<Sentence> arraySentences;

    public SentenceRepository(JsonMapper jsonMapper)
        throws IOException{

        try (InputStream inputStream =
                new ClassPathResource("data/sentences.json")
                        .getInputStream()) {

            this.arraySentences = jsonMapper.readValue(
                    inputStream,
                    new TypeReference<List<Sentence>>() {}
            );
        }
    }

    public List<Sentence> findAll() {
        return arraySentences;
    }

    /**
     *
     * @param id Procura a frase pelo o identificador. Buscar pelo índice
     *           é buscar a posição dentro da lista.
     *           Posição do índice é != de número do identificador.
     */

    public Optional<Sentence> findById (int id){
        return arraySentences.stream()
                .filter(sentence -> sentence.id() == id)
                .findFirst();
    }

    public Sentence getRandomSentence() {
        int id = (int) Math.floor(
                Math.random() * arraySentences.size()
        );

        return arraySentences.get(id);
    }
}
