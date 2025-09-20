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
            if (!term.endsWith(suffix) || term.length() <= suffix.length()) continue;
            if (term.endsWith("'s") || term.endsWith("’s")) continue;

            String stem = term.substring(0, term.length() - suffix.length());

            // Handle double consonant for "ing" or "ed"
            if ((suffix.equals("ing") || suffix.equals("ed")) && stem.length() > 1) {
                int len = stem.length();
                if (stem.charAt(len - 1) == stem.charAt(len - 2)) {
                    stem = stem.substring(0, len - 1);
                }
            }

            return new Token(stem);
        }

        return token;
    }

}
