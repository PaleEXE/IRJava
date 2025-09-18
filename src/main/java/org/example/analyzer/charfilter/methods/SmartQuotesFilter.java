package org.example.analyzer.charfilter.methods;

import org.example.analyzer.charfilter.CharFilter;

public class SmartQuotesFilter implements CharFilter {
    private static final String dQuotes = "“”";
    private static final String sQuotes = "’";

    public String filter(String text) {
        StringBuilder sb = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (dQuotes.contains(String.valueOf(c))) {
                sb.append('"');
                continue;
            }
            if (sQuotes.contains(String.valueOf(c))) {
                sb.append('\'');
                continue;
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
