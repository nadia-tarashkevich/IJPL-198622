package org.support.jetbrains.featurea;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FeatureAServiceImplTest {

    @Test
    void processUppercasesAndPrefixes() {
        var svc = new FeatureAServiceImpl();
        assertEquals("[feature-a] HELLO", svc.process(" hello"));
        assertEquals("", svc.process(null));
    }
}
