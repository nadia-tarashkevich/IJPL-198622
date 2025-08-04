package org.support.jetbrains.featurea;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FeatureAIntegrationTest {

    @Test
    void endToEndProcessing() {
        var service = new FeatureAServiceImpl();
        String result = service.process("  integrate me ");
        assertEquals("[feature-a] INTEGRATE ME", result);
    }
}
