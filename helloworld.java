import java.util.Scanner;

public class AutomatedDiagnosisSystem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter medical report data: ");
        String report = scanner.nextLine();

        // Analyze the report to diagnose the condition and suggest treatment
        Diagnosis diagnosis = analyzeReport(report);

        // Display the diagnosis and treatment recommendation
        System.out.println("Diagnosis: " + diagnosis.getCondition());
        System.out.println("Suggested Treatment: " + diagnosis.getTreatment());

        scanner.close();
    }

    /**
     * Analyzes the medical report text and returns a Diagnosis object.
     * This example uses simple keyword-based rules to determine a diagnosis.
     *
     * @param report the medical report as a String
     * @return Diagnosis object containing the condition and treatment recommendation
     */
    public static Diagnosis analyzeReport(String report) {
        // Normalize text for case-insensitive matching
        report = report.toLowerCase();

        // Check for specific conditions based on keywords
        if (report.contains("fever") && report.contains("cough")) {
            return new Diagnosis("Influenza (Flu)", "Rest, hydration, and consider antiviral medications if within 48 hours of symptom onset.");
        } else if (report.contains("chest pain") || report.contains("shortness of breath")) {
            return new Diagnosis("Possible Cardiac Issue", "Seek immediate medical attention. Further tests like an ECG or blood tests are recommended.");
        } else if (report.contains("headache") && report.contains("nausea")) {
            return new Diagnosis("Migraine", "Over-the-counter pain relievers, rest, and avoidance of known triggers.");
        } else if (report.contains("abdominal pain") && report.contains("diarrhea")) {
            return new Diagnosis("Gastroenteritis", "Stay hydrated and rest. Consult a doctor if symptoms persist.");
        } else {
            // Default case when no known patterns match
            return new Diagnosis("Undetermined", "Further evaluation and tests are needed to determine the condition.");
        }
    }
}

/**
 * The Diagnosis class holds the result of the analysis: the identified condition
 * and the suggested treatment.
 */
class Diagnosis {
    private String condition;
    private String treatment;

    public Diagnosis(String condition, String treatment) {
        this.condition = condition;
        this.treatment = treatment;
    }

    public String getCondition() {
        return condition;
    }

    public String getTreatment() {
        return treatment;
    }
}