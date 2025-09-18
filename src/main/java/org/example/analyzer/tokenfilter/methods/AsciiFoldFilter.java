package org.example.analyzer.tokenfilter.methods;

import org.example.analyzer.Token;
import org.example.analyzer.tokenfilter.TokenFilter;

import java.text.Normalizer;
import java.util.List;

public class AsciiFoldFilter implements TokenFilter {
    public List<Token> apply(List<Token> tokens) {
        return tokens
                .stream()
                .map(token -> Normalizer
                        .normalize(token.term(), Normalizer.Form.NFD)
                        .replaceAll("\\p{M}", ""))
                .map(Token::new)
                .toList();
    }
}
