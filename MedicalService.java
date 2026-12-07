
public abstract class MedicalService {

    protected String serviceCode;
    protected String patientName;
    protected String serviceDate;

    // Three-argument constructor
    public MedicalService(String serviceCode, String patientName,
                          String serviceDate) {

        this.serviceCode = serviceCode;
        this.patientName = patientName;
        this.serviceDate = serviceDate;
    }

    // Abstract method for calculating service charges
    public abstract double calculateCharge();

    // Display service details
    public void displayServiceDetails() {

        System.out.println("Service Code: " + serviceCode);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Service Date: " + serviceDate);
    }
}
