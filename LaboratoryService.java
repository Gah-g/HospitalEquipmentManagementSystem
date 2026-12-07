
public class LaboratoryService extends MedicalService {

    private int numberOfTests;
    private double costPerTest;

    // Constructor
    public LaboratoryService(String serviceCode, String patientName,
                             String serviceDate, int numberOfTests,
                             double costPerTest) {

        super(serviceCode, patientName, serviceDate);

        this.numberOfTests = numberOfTests;
        this.costPerTest = costPerTest;
    }

    // Calculate laboratory service charge
    @Override
    public double calculateCharge() {
        return numberOfTests * costPerTest;
    }
}
