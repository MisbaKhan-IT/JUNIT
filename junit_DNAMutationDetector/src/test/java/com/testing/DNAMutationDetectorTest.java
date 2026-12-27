package com.testing;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DNAMutationDetectorTest {

    DNAMutationDetector detector = new DNAMutationDetector();

    @Test
    void testNoMutation() {
        assertTrue(detector.detectMutations("ATGC", "ATGC")
                .contains("No Mutation Found"));
    }

    @Test
    void testPointMutation() {
        assertTrue(detector.detectMutations("ATGC", "ATGT")
                .get(0).contains("Point Mutation"));
    }

    @Test
    void testDeletion() {
        assertTrue(detector.detectMutations("ATGCAT", "ATGC")
                .get(0).contains("Deletion"));
    }

    @Test
    void testInsertion() {
        assertTrue(detector.detectMutations("ATGC", "ATGCAT")
                .get(0).contains("Insertion"));
    }

    @Test
    void testInvalidLetter() {
        assertThrows(IllegalArgumentException.class, () -> {
            detector.detectMutations("ATGC", "ATGX");
        });
    }

    @Test
    void testHighRisk() {
        assertTrue(detector.checkRisk("ATGCATGC", "TTTTATGC")
                .contains("High Risk"));
    }
}