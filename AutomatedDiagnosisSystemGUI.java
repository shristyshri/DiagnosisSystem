import java.awt.*;
import java.awt.event.*;
import java.io.*;
import javax.swing.*;

public class AutomatedDiagnosisSystemGUI extends JFrame {

    private JTextField nameField, ageField;
    private JTextArea reportArea;
    private JButton diagnoseButton;
    private JLabel diagnosisLabel, treatmentLabel;

    public AutomatedDiagnosisSystemGUI() {
        setTitle("Automated Diagnosis System");
        setSize(650, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        initializeComponents();
    }

    private void initializeComponents() {
        getContentPane().setBackground(new Color(230, 240, 255));
        setLayout(new BorderLayout(10, 10));

        JPanel inputPanel = new JPanel(new GridLayout(5, 1, 5, 5));
        inputPanel.setBackground(new Color(230, 240, 255));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        nameField = new JTextField();
        ageField = new JTextField();
        reportArea = new JTextArea(5, 40);
        reportArea.setLineWrap(true);
        reportArea.setWrapStyleWord(true);
        reportArea.setFont(new Font("Serif", Font.PLAIN, 16));
        JScrollPane scrollPane = new JScrollPane(reportArea);

        diagnoseButton = new JButton("Diagnose");
        diagnoseButton.setFont(new Font("Arial", Font.BOLD, 16));
        diagnoseButton.setBackground(new Color(100, 149, 237));
        diagnoseButton.setForeground(Color.WHITE);
        diagnoseButton.addActionListener(new DiagnoseButtonListener());

        inputPanel.add(new JLabel("Patient Name:"));
        inputPanel.add(nameField);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Enter Symptoms:"));

        JPanel centerPanel = new JPanel(new BorderLayout());
        centerPanel.setBackground(new Color(230, 240, 255));
        centerPanel.add(scrollPane, BorderLayout.CENTER);
        centerPanel.add(diagnoseButton, BorderLayout.SOUTH);

        diagnosisLabel = new JLabel("Diagnosis: ");
        treatmentLabel = new JLabel("Treatment: ");
        diagnosisLabel.setFont(new Font("Arial", Font.BOLD, 16));
        treatmentLabel.setFont(new Font("Arial", Font.BOLD, 16));
        diagnosisLabel.setHorizontalAlignment(SwingConstants.CENTER);
        treatmentLabel.setHorizontalAlignment(SwingConstants.CENTER);

        JPanel resultPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        resultPanel.setBackground(new Color(230, 240, 255));
        resultPanel.add(diagnosisLabel);
        resultPanel.add(treatmentLabel);

        add(inputPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(resultPanel, BorderLayout.SOUTH);
    }

    private class DiagnoseButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent e) {
            String name = nameField.getText().trim();
            String age = ageField.getText().trim();
            String report = reportArea.getText().trim();

            if (name.isEmpty() || age.isEmpty() || report.isEmpty()) {
                JOptionPane.showMessageDialog(null, "Please fill in all fields.", "Input Required", JOptionPane.WARNING_MESSAGE);
            } else {
                Diagnosis diagnosis = AutomatedDiagnosisSystem.analyzeReport(report);

                diagnosisLabel.setText("Diagnosis: " + diagnosis.getCondition());
                treatmentLabel.setText("Treatment: " + diagnosis.getTreatment());

                // Save patient data to file
                //bufferwriter add text data to character output stream
                //we used true here so that the new data should be saved with existing data
                try (BufferedWriter writer = new BufferedWriter(new FileWriter("patient_records.txt", true))) {
                    writer.write("Name: " + name);
                    writer.newLine();
                    writer.write("Age: " + age);
                    writer.newLine();
                    writer.write("Symptoms: " + report);
                    writer.newLine();
                    writer.write("Diagnosis: " + diagnosis.getCondition());
                    writer.newLine();
                    writer.write("Treatment: " + diagnosis.getTreatment());
                    writer.newLine();
                    writer.write("-----");
                    writer.newLine();
                } catch (IOException ex) {
                    ex.printStackTrace();
                }

                // Show result in popup
                JOptionPane.showMessageDialog(null,
                        "Diagnosis: " + diagnosis.getCondition() + "\nTreatment: " + diagnosis.getTreatment(),
                        "Diagnosis Result",
                        JOptionPane.INFORMATION_MESSAGE);

                // Friendly note
                JOptionPane.showMessageDialog(null,
                        "Take care! 💙\nIf you need further help, we are always here for you.\nThank you!",
                        "Health Advisory",
                        JOptionPane.PLAIN_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new AutomatedDiagnosisSystemGUI().setVisible(true);
        });
    }
}

// Diagnosis Analyzer Class
class AutomatedDiagnosisSystem {
    public static Diagnosis analyzeReport(String report) {
        report = report.toLowerCase();

        // Advanced Conditions
        if (report.contains("fever") && report.contains("cough") && report.contains("breathing difficulty")) {
            return new Diagnosis("COVID-19",
                    "Isolate, get tested immediately, monitor oxygen levels, and consult a doctor.");
        } else if (report.contains("high fever") && report.contains("joint pain") && report.contains("rash")) {
            return new Diagnosis("Dengue Fever",
                    "Hydration, rest, and immediate medical attention if bleeding occurs.");
        } else if (report.contains("abdominal pain") && report.contains("lower right") && report.contains("vomiting")) {
            return new Diagnosis("Appendicitis",
                    "Immediate surgery is often required. Visit the emergency room.");
        } else if (report.contains("persistent sadness") || report.contains("loss of interest") || report.contains("fatigue")) {
            return new Diagnosis("Depression",
                    "Seek counseling, therapy, and medical evaluation for antidepressants if needed.");
        } else if (report.contains("sneezing") && report.contains("itchy eyes") && report.contains("runny nose")) {
            return new Diagnosis("Allergic Rhinitis (Allergy)",
                    "Avoid allergens, take antihistamines, and consult an allergist if severe.");
        }

        // Basic/Common Conditions
        else if (report.contains("sore throat") || report.contains("throat pain")) {
            return new Diagnosis("Common Cold",
                    "Drink warm fluids, rest, and take throat lozenges or mild pain relievers.");
        } else if (report.contains("vomiting") && report.contains("nausea") && report.contains("headache")) {
            return new Diagnosis("Food Poisoning",
                    "Avoid solid food, stay hydrated, and see a doctor if symptoms persist.");
        } else if (report.contains("back pain") || report.contains("spine pain")) {
            return new Diagnosis("Lower Back Pain",
                    "Rest, gentle stretching, and avoid heavy lifting. Apply ice or heat as needed.");
        } else if (report.contains("frequent urination") && report.contains("burning")) {
            return new Diagnosis("Urinary Tract Infection (UTI)",
                    "Drink plenty of water and consult a doctor for antibiotics.");
        } else if (report.contains("skin redness") || report.contains("itching") || report.contains("swelling")) {
            return new Diagnosis("Skin Allergy",
                    "Apply antihistamine creams and avoid known irritants. Consult a dermatologist if severe.");
        }

        // Existing Conditions
        else if (report.contains("fever") && report.contains("cough")) {
            return new Diagnosis("Influenza (Flu)",
                    "Rest, hydration, and consider antiviral medications if within 48 hours of symptom onset.");
        } else if (report.contains("chest pain") || report.contains("shortness of breath")) {
            return new Diagnosis("Possible Cardiac Issue",
                    "Seek immediate medical attention. Further tests like an ECG or blood tests are recommended.");
        } else if (report.contains("headache") && report.contains("nausea")) {
            return new Diagnosis("Migraine",
                    "Over-the-counter pain relievers, rest, and avoidance of known triggers.");
        } else if (report.contains("abdominal pain") && report.contains("diarrhea")) {
            return new Diagnosis("Gastroenteritis",
                    "Stay hydrated and rest. Consult a doctor if symptoms persist.");
        }

        // Fallback
        else {
            return new Diagnosis("Undetermined",
                    "Further evaluation and tests are needed to determine the condition.");
        }
    }
}

// Diagnosis Class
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













    

