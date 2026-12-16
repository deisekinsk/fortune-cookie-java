package com.deisekinsk.fortune_cookie.model;

/**
 * Representa uma frase exibida pelo sistema de biscoito da sorte.
 * <p>
 * Um record cria uma classe imutável destinada
 * principalmente a transportar dados (DTO). Gera automaticamente os
 * métodos de acesso, construtor canônico, {@code equals}, {@code hashCode} e {@code toString}.
 * </p>
 *
 * @param id   O identificador único da frase.
 * @param text O conteúdo da frase.
 */

public record Sentence (int id, String text) {
}
