
import java.util.ArrayList;

public class HospitalBillingManager {

    public static void main(String[] args) {

        // Create a collection of medical services
        ArrayList<MedicalService> services = new ArrayList<>();

        // Add two laboratory services
        services.add(new LaboratoryService(
                "LAB001", "John Mensah", "07/12/2026",
                4, 150.00
        ));

        services.add(new LaboratoryService(
                "LAB002", "Akosua Boateng", "07/12/2026",
                3, 200.00
        ));

        // Add two imaging services
        services.add(new ImagingService(
                "IMG001", "Kwame Asante", "07/12/2026",
                "MRI Scan", 1200.00, 300.00
        ));

        services.add(new ImagingService(
                "IMG002", "Abena Owusu", "07/12/2026",
                "CT Scan", 900.00, 150.00
        ));

        // Add two consultation services
        services.add(new ConsultationService(
                "CON001", "Kofi Addo", "07/12/2026",
                "General Consultation", 250.00, 0.00
        ));

        services.add(new ConsultationService(
                "CON002", "Ama Osei", "07/12/2026",
                "Specialist Consultation", 400.00, 350.00
        ));

        double totalAmount = 0.0;

        double highestCharge = -1.0;
        MedicalService mostExpensiveService = null;

        // Display all services and calculate their charges
        System.out.println("========================================");
        System.out.println("   HOSPITAL MEDICAL SERVICE BILLING");
        System.out.println("========================================");

        for (MedicalService service : services) {

            System.out.println("\n----------------------------------------");

            service.displayServiceDetails();

            // Polymorphism: calls the appropriate subclass method
            double charge = service.calculateCharge();

            System.out.printf("Service Charge: GHS %.2f%n", charge);

            totalAmount += charge;

            // Identify the most expensive service
            if (charge > highestCharge) {
                highestCharge = charge;
                mostExpensiveService = service;
            }
        }

        // Display total amount payable
        System.out.println("\n========================================");
        System.out.printf("Total Amount Payable: GHS %.2f%n",
                          totalAmount);

        // Display the most expensive service
        System.out.println("\nMOST EXPENSIVE SERVICE");
        System.out.println("----------------------------------------");

        if (mostExpensiveService != null) {
            mostExpensiveService.displayServiceDetails();

            System.out.printf("Highest Service Charge: GHS %.2f%n",
                              highestCharge);
        }

        System.out.println("\nBilling process completed successfully.");
        System.out.println("========================================");
    }
}
