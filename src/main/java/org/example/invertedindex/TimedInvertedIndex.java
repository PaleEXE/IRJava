package org.example.invertedindex;

import org.example.analyzer.Token;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.function.Supplier;

public class TimedInvertedIndex extends AbstractInvertedIndex {
    private final InvertedIndex wrapper;

    public TimedInvertedIndex(InvertedIndex invertedIndex) {
        this.wrapper = invertedIndex;
    }

    private void logTime(String methodName, Runnable action) {
        long start = System.nanoTime();
        action.run();
        long end = System.nanoTime();
        System.out.printf("%-40s: %.3f ms%n", methodName, (end - start) / 1_000_000.0);
    }

    private <T> T logTime(String methodName, Supplier<T> action) {
        long start = System.nanoTime();
        T result = action.get();
        long end = System.nanoTime();
        System.out.printf("%-40s: %.3f ms%n", methodName, (end - start) / 1_000_000.0);
        return result;
    }

    public void addDoc(String docName, String docContent) {
        logTime("addDoc", () -> wrapper.addDoc(docName, docContent));
    }

    public HashMap<Token, Integer> countTerms(String content) {
        return logTime("countTerms", () -> wrapper.countTerms(content));
    }

    public void addCollectionFromDirectory(String path) {
        logTime("addCollectionFromDirectory", () -> wrapper.addCollectionFromDirectory(path));
    }

    public void addFromFile(File file) {
        logTime("addFromFile", () -> wrapper.addFromFile(file));
    }

    public List<Result> search(String query) {
        return logTime("search", () -> wrapper.search(query));
    }
}
