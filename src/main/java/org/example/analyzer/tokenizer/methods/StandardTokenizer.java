package org.example.analyzer.tokenizer.methods;

import org.example.analyzer.Token;
import org.example.analyzer.tokenizer.Tokenizer;

import java.util.List;

public class StandardTokenizer implements Tokenizer {
    public List<Token> tokenize(String text) {
        return Token.fromArrayString(text.split("[^\\p{L}\\p{Mn}\\p{Nd}_'’]+"));
    }
}
