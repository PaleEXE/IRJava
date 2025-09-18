package org.example.analyzer.tokenfilter.methods;

import org.example.analyzer.tokenfilter.TokenFilter;
import org.example.analyzer.Token;

import java.util.List;

public class StopWordsFilter implements TokenFilter {
    List<String> stopWords = List.of("the", "and", "of", "to", "in", "a", "an", "is", "it", "for", "on");

    public List<Token> apply(List<Token> tokens) {
        return tokens.stream().filter(token -> !stopWords.contains(token.term())).toList();
    }
}
