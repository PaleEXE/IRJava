package org.example.invertedindex;

import org.example.analyzer.Token;

import java.io.File;
import java.util.HashMap;
import java.util.List;

public abstract class AbstractInvertedIndex {
    abstract public void addDoc(String docName, String docContent);
    abstract public HashMap<Token, Integer> countTerms(String content);
    abstract public void addCollectionFromDirectory(String path);
    abstract public void addFromFile(File file);
    abstract public List<Result> search(String query);
}
