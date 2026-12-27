package com.testing;
import java.util.ArrayList;
import java.util.List;

public class DNAMutationDetector {

    public List<String> detectMutations(String normal, String patient) {
        validate(normal);
        validate(patient);

        List<String> result = new ArrayList<>();

        if (patient.length() < normal.length()) {
            result.add("Deletion Mutation: " + (normal.length() - patient.length()) + " letter missing");
        } else if (patient.length() > normal.length()) {
            result.add("Insertion Mutation: " + (patient.length() - normal.length()) + " extra letter found");
        }

        int minLength = Math.min(normal.length(), patient.length());

        for (int i = 0; i < minLength; i++) {
            if (normal.charAt(i) != patient.charAt(i)) {
                result.add("Point Mutation at position " + (i + 1) + ": "
                        + normal.charAt(i) + " -> " + patient.charAt(i));
            }
        }

        if (result.isEmpty()) {
            result.add("No Mutation Found");
        }
        return result;
    }

    public String checkRisk(String normal, String patient) {
        List<String> mutations = detectMutations(normal, patient);

        if (mutations.contains("No Mutation Found")) {
            return "Low Risk: DNA is Normal";
        } else if (mutations.size() == 1) {
            return "Medium Risk: One mutation found, doctor consultation recommended";
        } else {
            return "High Risk: Multiple mutations found";
        }
    }

    private void validate(String dna) {
        if (dna == null || dna.isEmpty()) {
            throw new IllegalArgumentException("DNA sequence cannot be empty");
        }
        for (char c : dna.toCharArray()) {
            if (c != 'A' && c != 'T' && c != 'G' && c != 'C') {
                throw new IllegalArgumentException("Invalid DNA letter: " + c);
            }
        }
    }

    public static void main(String[] args) {
        DNAMutationDetector detector = new DNAMutationDetector();
        String normal = "ATGCATGC";
        String patient = "ATGTATGC";

        System.out.println(detector.detectMutations(normal, patient));
        System.out.println(detector.checkRisk(normal, patient));
    }
}