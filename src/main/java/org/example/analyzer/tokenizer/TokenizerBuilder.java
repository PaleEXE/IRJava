package org.example.analyzer.tokenizer;

import org.example.analyzer.enums.TokenizerType;
import org.example.analyzer.tokenizer.methods.StandardTokenizer;
import org.example.analyzer.tokenizer.methods.WhiteSpaceTokenizer;

public class TokenizerBuilder {
    public static Tokenizer create(TokenizerType type) {
        return switch (type) {
            case WHITESPACE     -> new WhiteSpaceTokenizer();
            case STANDARD       -> new StandardTokenizer();
        };
    }
}
