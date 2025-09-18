package org.example.analyzer;

import java.util.ArrayList;
import java.util.List;

public record Token(String term) {
    static public List<Token> fromArrayString(String[] input) {
        List<Token> result = new ArrayList<>();
        for (String term : input) {
            result.add(new Token(term));
        }
        return result;
    }

    @Override
    public String toString() {
        return term;
    }
}
