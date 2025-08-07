package org.example.utils;

import java.util.ArrayList;
import java.util.List;

// checks similar names for the search operation
public class NameMatcher {
    public static List<String> getSimilarNames(List<String> names, String givenName) {
        List<String> similarNames = new ArrayList<>();
        for (String name : names) {
            if (name.toLowerCase().contains(givenName.toLowerCase())) {
                similarNames.add(name);
            }
        }
        return similarNames;
    }
}
