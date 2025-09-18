package org.example.analyzer.registry;

import org.example.analyzer.*;
import org.example.analyzer.enums.*;
import org.example.analyzer.builder.AnalyzerBuilder;
import org.example.analyzer.tokenizer.methods.*;
import org.example.analyzer.charfilter.methods.*;
import org.example.analyzer.tokenfilter.methods.*;
import java.util.*;

public class AnalyzerRegistry {
    private static final Map<String, Analyzer> registry = new HashMap<>();

    static {
        // default analyzers
        registry.put("standard", AnalyzerBuilder.create()
                .addCharFilter(CharFilterType.HTML_STRIP)
                .tokenizer(TokenizerType.STANDARD)
                .addTokenFilter(TokenFilterType.LOWERCASE)
                .addTokenFilter(TokenFilterType.ASCII_FOLD)
                .build());

        registry.put("english", AnalyzerBuilder.create()
                .addCharFilter(CharFilterType.HTML_STRIP)
                .addCharFilter(CharFilterType.MAPPING_SMART_QUOTES)
                .tokenizer(TokenizerType.STANDARD)
                .addTokenFilter(TokenFilterType.LOWERCASE)
                .addTokenFilter(TokenFilterType.ASCII_FOLD)
                .addTokenFilter(TokenFilterType.STOP_EN)
                .addTokenFilter(TokenFilterType.PORTER_LITE)
                .build());
    }
    public static Analyzer get(String name) {
        Analyzer a = registry.get(name);
        if (a == null) {
            throw new IllegalArgumentException("Analyzer not found: " + name);
        }
        return a;
    }
}
