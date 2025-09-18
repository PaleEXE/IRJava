package org.example.analyzer.tokenfilter.methods;

import org.example.analyzer.Token;
import org.example.analyzer.tokenfilter.TokenFilter;

import java.util.List;

public class LowerCaseFilter implements TokenFilter {
    public List<Token> apply(List<Token> tokens) {

        return tokens
                .stream()
                .map((token -> token.term().toLowerCase()))
                .map(Token::new).toList();
    }
}
