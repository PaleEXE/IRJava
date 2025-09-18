package org.example.analyzer.builder;

import org.example.analyzer.Analyzer;
import org.example.analyzer.charfilter.CharFilter;
import org.example.analyzer.charfilter.CharFilterBuilder;
import org.example.analyzer.enums.CharFilterType;
import org.example.analyzer.enums.TokenFilterType;
import org.example.analyzer.enums.TokenizerType;
import org.example.analyzer.tokenfilter.TokenFilter;
import org.example.analyzer.tokenfilter.TokenFilterBuilder;
import org.example.analyzer.tokenizer.Tokenizer;
import org.example.analyzer.tokenizer.TokenizerBuilder;

import java.util.ArrayList;
import java.util.List;

public class AnalyzerBuilder {
    private final List<CharFilter>    charFilters  = new ArrayList<>();
    private final List<TokenFilter>   tokenFilters = new ArrayList<>();
    private Tokenizer           tokenizer;

    public static AnalyzerBuilder create() {
        return new AnalyzerBuilder();
    }

    public AnalyzerBuilder addCharFilter(CharFilterType type) {
        this.charFilters.add(CharFilterBuilder.create(type));
        return this;
    }

    public AnalyzerBuilder tokenizer(TokenizerType type) {
        this.tokenizer = TokenizerBuilder.create(type);
        return this;
    }

    public AnalyzerBuilder addTokenFilter(TokenFilterType type) {
        this.tokenFilters.add(TokenFilterBuilder.create(type));
        return this;
    }

    /** Build an Analyzer that executes: charFilters -> tokenizer -> tokenFilters */
    public Analyzer build() {
        return new TextAnalyzer(this.charFilters, this.tokenizer, this.tokenFilters);
    }
}

