
public class PatientMonitor extends MedicalEquipment {

    private int numberOfChannels;
    private boolean portable;

    // Constructor
    public PatientMonitor(String equipmentId, String equipmentName,
                          String manufacturer, double purchasePrice,
                          int numberOfChannels, boolean portable) {

        super(equipmentId, equipmentName, manufacturer, purchasePrice);

        if (numberOfChannels <= 0) {
            throw new IllegalArgumentException("Number of channels must be positive.");
        }

        this.numberOfChannels = numberOfChannels;
        this.portable = portable;
    }

    // Getters
    public int getNumberOfChannels() {
        return numberOfChannels;
    }

    public boolean isPortable() {
        return portable;
    }

    // Override the display method
    @Override
    public void displayEquipmentDetails() {

        super.displayEquipmentDetails();

        System.out.println("Number of Channels: " + numberOfChannels);
        System.out.println("Portable: " + (portable ? "Yes" : "No"));
    }
}
