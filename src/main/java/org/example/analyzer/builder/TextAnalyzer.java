package org.example.analyzer.builder;

import org.example.analyzer.Analyzer;
import org.example.analyzer.Token;
import org.example.analyzer.charfilter.CharFilter;
import org.example.analyzer.tokenfilter.TokenFilter;
import org.example.analyzer.tokenizer.Tokenizer;

import java.util.ArrayList;
import java.util.List;

public class TextAnalyzer implements Analyzer {
    private List<CharFilter> charFilters;
    private Tokenizer tokenizer;
    private List<TokenFilter> tokenFilters;

    TextAnalyzer(
            List<CharFilter> charFilters,
            Tokenizer tokenizer,
            List<TokenFilter> tokenFilters
    ) {
        this.charFilters = charFilters;
        this.tokenizer = tokenizer;
        this.tokenFilters = tokenFilters;
    }

    public List<Token> analyze(String text) {
        if (text == null || text.isBlank()) {
            return List.of();
        }

        for (CharFilter charFilter : this.charFilters) {
            text = charFilter.filter(text);
        }

        List<Token> result = this.tokenizer.tokenize(text);
        for (TokenFilter tokenFilter : this.tokenFilters) {
            result = tokenFilter.apply(result);
        }

        return result;
    }
}
