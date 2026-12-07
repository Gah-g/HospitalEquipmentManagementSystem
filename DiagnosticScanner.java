
public class DiagnosticScanner extends MedicalEquipment {

    private String scanningType;
    private int maximumScanDuration;

    // Constructor
    public DiagnosticScanner(String equipmentId, String equipmentName,
                             String manufacturer, double purchasePrice,
                             String scanningType, int maximumScanDuration) {

        super(equipmentId, equipmentName, manufacturer, purchasePrice);

        if (scanningType == null || scanningType.trim().isEmpty()) {
            throw new IllegalArgumentException("Scanning type cannot be empty.");
        }

        if (maximumScanDuration <= 0) {
            throw new IllegalArgumentException("Scan duration must be positive.");
        }

        this.scanningType = scanningType;
        this.maximumScanDuration = maximumScanDuration;
    }

    // Getters
    public String getScanningType() {
        return scanningType;
    }

    public int getMaximumScanDuration() {
        return maximumScanDuration;
    }

    // Override the display method
    @Override
    public void displayEquipmentDetails() {

        super.displayEquipmentDetails();

        System.out.println("Scanning Type: " + scanningType);
        System.out.println("Maximum Scan Duration: "
                           + maximumScanDuration + " minutes");
    }
}
