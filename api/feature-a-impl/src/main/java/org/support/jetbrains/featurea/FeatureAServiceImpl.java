package org.support.jetbrains.featurea;

import org.support.jetbrains.api.FeatureAService;

public class FeatureAServiceImpl implements FeatureAService {
    @Override
    public String process(String input) {
        if (input == null) return "";
        return "[feature-a] " + input.trim().toUpperCase();
    }
}
