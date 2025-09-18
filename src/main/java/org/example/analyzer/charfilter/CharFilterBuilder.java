package org.example.analyzer.charfilter;

import org.example.analyzer.charfilter.methods.HTMLStripFilter;
import org.example.analyzer.charfilter.methods.NormailzeDashesFilter;
import org.example.analyzer.charfilter.methods.SmartQuotesFilter;
import org.example.analyzer.enums.CharFilterType;

public class CharFilterBuilder {
    static public CharFilter create(CharFilterType type) {
        return switch (type) {
            case HTML_STRIP           -> new HTMLStripFilter();
            case MAPPING_SMART_QUOTES -> new SmartQuotesFilter();
            case NORMALIZE_DASHES     -> new NormailzeDashesFilter();
        };
    }
}
