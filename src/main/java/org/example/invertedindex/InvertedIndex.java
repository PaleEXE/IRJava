package org.example.invertedindex;

import org.example.analyzer.Analyzer;
import org.example.analyzer.Token;

import java.io.*;
import java.nio.file.Files;
import java.util.*;

public class InvertedIndex extends AbstractInvertedIndex {
    private final Analyzer analyzer;
    private final List<String> docCollection = new ArrayList<>();
    private final PostingMap index = new PostingMap();

    public InvertedIndex(Analyzer analyzer) {
        this.analyzer = analyzer;
    }

    public void addDoc(String docName, String docContent) {
        HashMap<Token, Integer> count = this.countTerms(docContent);
        this.index.add(this.docCollection.size(), count);
        this.docCollection.add(docName);
    }

    public HashMap<Token, Integer> countTerms(String content) {
        HashMap<Token, Integer> result = new HashMap<>();
        List<Token> tokens = this.analyzer.analyze(content);

        for (Token token : tokens) {
            if (result.containsKey(token)) result.put(token, result.get(token) + 1);
            else result.put(token, 1);
        }

        return result;
    }

    public void addCollectionFromDirectory(String path) {
        File dir = new File(path);
        if (!dir.isDirectory()) {
            throw new IllegalArgumentException("Not a directory: " + path);
        }

        for (File file : Objects.requireNonNull(dir.listFiles())) {
            this.addFromFile(file);
        }
    }

    public void addFromFile(File file) {
        if (file.getName().endsWith(".txt")) {
            try {
                String content = Files.readString(file.toPath());
                String fileName = file.getName().substring(0, file.getName().length() - 4);
                this.addDoc(fileName, content);
            } catch (IOException e) {
                System.err.println("Error reading file: " + file.getAbsolutePath());
            }
        }
    }

    public List<Result> search(String query) {
        List<Token> tokens = this.analyzer.analyze(query);
        List<Double> scores = new ArrayList<>(Collections.nCopies(this.docCollection.size(), 0d));

        for (Token token : tokens) {
            List<TermFreq> termFreqs = this.index.posting.get(token);
            if (termFreqs == null) continue; // token not found

            int docFreq = termFreqs.size();
            for (TermFreq termFreq : termFreqs) {
                double score = this.TFIDF(termFreq, docFreq);
                scores.set(termFreq.docId(), scores.get(termFreq.docId()) + score);
            }
        }

        List<Integer> docIds = new ArrayList<>();
        for (int i = 0; i < docCollection.size(); i++) {
            docIds.add(i);
        }

        docIds.sort((a, b) -> Double.compare(scores.get(b), scores.get(a)));

        List<Result> results = new ArrayList<>();
        for (Integer id : docIds) {
            if (scores.get(id) > 0) {
                results.add(new Result(docCollection.get(id),  scores.get(id)));
            }
        }

        return results;
    }

    private Double TFIDF(TermFreq termFreq, Integer docFreq) {
        Double tf = Math.log10(termFreq.count() + 1);
        Double idf = Math.log10((double) this.docCollection.size() / docFreq);
        return tf * idf;
    }
}
