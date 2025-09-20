package org.example;

import org.example.analyzer.Analyzer;
import org.example.analyzer.builder.AnalyzerBuilder;
import org.example.analyzer.enums.CharFilterType;
import org.example.analyzer.enums.TokenFilterType;
import org.example.analyzer.enums.TokenizerType;
import org.example.invertedindex.InvertedIndex;
import org.example.invertedindex.Result;
import org.example.invertedindex.TimedInvertedIndex;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        Analyzer analyzer = AnalyzerBuilder.create()
                .addCharFilter(CharFilterType.HTML_STRIP)
                .addCharFilter(CharFilterType.NORMALIZE_DASHES)
                .addCharFilter(CharFilterType.MAPPING_SMART_QUOTES)
                .tokenizer(TokenizerType.STANDARD)
                .addTokenFilter(TokenFilterType.LOWERCASE)
                .addTokenFilter(TokenFilterType.ASCII_FOLD)
                .build();

        InvertedIndex invertedIndex = new InvertedIndex(analyzer);
        TimedInvertedIndex timedInvertedIndex = new TimedInvertedIndex(invertedIndex);
        timedInvertedIndex.addCollectionFromDirectory("songs");
        List<Result> resultList = timedInvertedIndex.search("bad love");
        System.out.printf("%-20s %s\n", "Document", "Score");
        System.out.println("----------------------------");

        for (Result result : resultList) {
            System.out.printf("%-20s %-20.3f%n", result.docName(), result.score());
        }
    }
}