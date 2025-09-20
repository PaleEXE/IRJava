package org.example.invertedindex;

import org.example.analyzer.Token;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PostingMap {
    public HashMap<Token, List<TermFreq>> posting = new HashMap<>();

    public void add(Integer docId, Map<Token, Integer> counter) {
        for (Map.Entry<Token, Integer> entry : counter.entrySet()) {
            Token token = entry.getKey();
            Integer freq = entry.getValue();
            TermFreq termFreq = new TermFreq(freq, docId);
            if(!posting.containsKey(token)) this.posting.put(token, new ArrayList<>());
            this.posting.get(token).add(termFreq);
        }
    }
}
