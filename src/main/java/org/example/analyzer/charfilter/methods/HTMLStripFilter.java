package org.example.analyzer.charfilter.methods;

import org.example.analyzer.charfilter.CharFilter;

public class HTMLStripFilter implements CharFilter {
    public String filter(String text) {
        if (text == null) return null;

        StringBuilder sb = new StringBuilder();
        boolean insideTag = false;

        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);

            if (c == '<') {
                insideTag = true;
            } else if (c == '>') {
                insideTag = false;
            } else if (!insideTag) {
                sb.append(c);
            }
        }
        return sb.toString();
    }
}
