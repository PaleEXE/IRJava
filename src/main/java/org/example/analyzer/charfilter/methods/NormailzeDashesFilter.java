package org.example.analyzer.charfilter.methods;

import org.example.analyzer.charfilter.CharFilter;

public class NormailzeDashesFilter implements CharFilter {
    public String filter(String text) {
        return text.replaceAll("[—–]", "-");
    }
}
