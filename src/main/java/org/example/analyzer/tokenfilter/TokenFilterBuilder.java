package org.example.analyzer.tokenfilter;

import org.example.analyzer.enums.TokenFilterType;
import org.example.analyzer.enums.TokenizerType;
import org.example.analyzer.tokenfilter.methods.*;

public class TokenFilterBuilder {
    public static TokenFilter create(TokenFilterType type) {
        return switch (type) {
            case LOWERCASE      -> new LowerCaseFilter();
            case STOP_EN        -> new StopWordsFilter();
            case ASCII_FOLD     -> new AsciiFoldFilter();
            case PORTER_LITE    -> new PorterLiteFilter();
            case EDGE_NGRAM_1_3 -> new EdgeNGramFilter();
        };
    }
}
