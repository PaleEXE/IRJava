package org.example.analyzer.tokenfilter.methods;

import org.example.analyzer.Token;
import org.example.analyzer.tokenfilter.TokenFilter;

import java.util.ArrayList;
import java.util.List;

public class EdgeNGramFilter implements TokenFilter {
    static public int minGramLength = 1;
    static public int maxGramLength = 3;

    public List<Token> apply(List<Token> tokens) {
        List<Token> result = new ArrayList<>();
        for (Token token : tokens) {
            int limit = Math.min(token.term().length(), maxGramLength);
            for (int i = minGramLength; i <= limit; i++) {
                result.add(new Token(token.term().substring(0, i)));
            }
        }
        return result;
    }
}
