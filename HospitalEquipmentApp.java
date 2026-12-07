
public class HospitalEquipmentApp {

    public static void main(String[] args) {

        // Create two patient monitors
        PatientMonitor monitor1 = new PatientMonitor(
                "PM001", "Patient Monitor", "Philips",
                15000.00, 8, true
        );

        PatientMonitor monitor2 = new PatientMonitor(
                "PM002", "Vital Signs Monitor", "Mindray",
                12000.00, 6, false
        );

        // Create two diagnostic scanners
        DiagnosticScanner scanner1 = new DiagnosticScanner(
                "DS001", "MRI Scanner", "Siemens",
                250000.00, "Magnetic Resonance Imaging", 60
        );

        DiagnosticScanner scanner2 = new DiagnosticScanner(
                "DS002", "CT Scanner", "GE Healthcare",
                180000.00, "Computed Tomography", 45
        );

        // Store all equipment in one array
        MedicalEquipment[] equipment = {
                monitor1, monitor2, scanner1, scanner2
        };

        // Display details of all equipment
        System.out.println("====================================");
        System.out.println(" HOSPITAL EQUIPMENT MANAGEMENT SYSTEM");
        System.out.println("====================================");

        double totalPurchaseValue = 0;

        for (MedicalEquipment item : equipment) {

            System.out.println("\n------------------------------------");
            item.displayEquipmentDetails();

            // Calculate depreciated value after three years
            double depreciatedValue = item.calculateDepreciatedValue(3);

            System.out.printf("Value After 3 Years: GHS %.2f%n",
                              depreciatedValue);

            // Add original purchase price to the total
            totalPurchaseValue += item.getPurchasePrice();
        }

        // Display total original purchase value
        System.out.println("\n====================================");
        System.out.printf("Total Original Purchase Value: GHS %.2f%n",
                          totalPurchaseValue);

        // Test depreciation with zero years
        System.out.println("\nTesting Depreciation with Zero Years:");

        double zeroYearValue = monitor1.calculateDepreciatedValue(0);

        System.out.printf("Original Value: GHS %.2f%n",
                          monitor1.getPurchasePrice());

        System.out.printf("Value After 0 Years: GHS %.2f%n",
                          zeroYearValue);

        // Test invalid year values
        System.out.println("\nTesting Invalid Year Values:");

        try {
            monitor1.calculateDepreciatedValue(-2);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nProgram completed successfully.");
    }
}
