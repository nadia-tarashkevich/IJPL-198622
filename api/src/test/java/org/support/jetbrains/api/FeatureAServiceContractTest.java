package org.support.jetbrains.api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FeatureAServiceContractTest {

    @Test
    void contractDefined() {
        // This test just ensures API is present and can be referenced
        FeatureAService service = input -> input.toUpperCase();
        assertEquals("HELLO", service.process("hello"));
    }
}
