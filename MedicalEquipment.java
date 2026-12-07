
public class MedicalEquipment {

    private String equipmentId;
    private String equipmentName;
    private String manufacturer;
    private double purchasePrice;

    // Constructor
    public MedicalEquipment(String equipmentId, String equipmentName,
                            String manufacturer, double purchasePrice) {

        if (purchasePrice <= 0) {
            throw new IllegalArgumentException("Purchase price must be greater than zero.");
        }

        if (equipmentId == null || equipmentId.trim().isEmpty()
                || equipmentName == null || equipmentName.trim().isEmpty()
                || manufacturer == null || manufacturer.trim().isEmpty()) {
            throw new IllegalArgumentException("Equipment details cannot be empty.");
        }

        this.equipmentId = equipmentId;
        this.equipmentName = equipmentName;
        this.manufacturer = manufacturer;
        this.purchasePrice = purchasePrice;
    }

    // Getters
    public String getEquipmentId() {
        return equipmentId;
    }

    public String getEquipmentName() {
        return equipmentName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public double getPurchasePrice() {
        return purchasePrice;
    }

    // Display general equipment information
    public void displayEquipmentDetails() {
        System.out.println("Equipment ID: " + equipmentId);
        System.out.println("Equipment Name: " + equipmentName);
        System.out.println("Manufacturer: " + manufacturer);
        System.out.printf("Purchase Price: GHS %.2f%n", purchasePrice);
    }

    // Calculate depreciated value at 10% per year
    public double calculateDepreciatedValue(int years) {

        if (years < 0) {
            throw new IllegalArgumentException("Years cannot be negative.");
        }

        return purchasePrice * Math.pow(0.90, years);
    }
}
