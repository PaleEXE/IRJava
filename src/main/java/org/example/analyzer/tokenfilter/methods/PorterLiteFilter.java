package org.example.analyzer.tokenfilter.methods;

import org.example.analyzer.Token;
import org.example.analyzer.tokenfilter.TokenFilter;

import java.util.List;

public class PorterLiteFilter implements TokenFilter {
    private static final List<String> suffixes = List.of("ing", "ed", "es", "s", "ly");

    @Override
    public List<Token> apply(List<Token> tokens) {
        return tokens.stream().map(PorterLiteFilter::suffixesRemove).toList();
    }

    private static Token suffixesRemove(Token token) {
        String term = token.term();

        for (String suffix : suffixes) {
            if (term.endsWith(suffix) && term.length() > suffix.length() && !term.endsWith("'s") && !term.endsWith("’s")) {
                String stem = term.substring(0, term.length() - suffix.length());

                // handle double consonant before 'ing' or 'ed'
                if ((suffix.equals("ing") || suffix.equals("ed")) && stem.length() > 1) {
                    char last = stem.charAt(stem.length() - 1);
                    char secondLast = stem.charAt(stem.length() - 2);
                    if (last == secondLast) {
                        stem = stem.substring(0, stem.length() - 1); // remove doubled consonant
                    }
                }
                return new Token(stem);
            }
        }
        return token;
    }
}
