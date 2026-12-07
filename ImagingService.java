
public class ImagingService extends MedicalService {

    private String scanType;
    private double baseCharge;
    private double contrastFee;

    // Constructor
    public ImagingService(String serviceCode, String patientName,
                          String serviceDate, String scanType,
                          double baseCharge, double contrastFee) {

        super(serviceCode, patientName, serviceDate);

        this.scanType = scanType;
        this.baseCharge = baseCharge;
        this.contrastFee = contrastFee;
    }

    // Calculate imaging service charge
    @Override
    public double calculateCharge() {
        return baseCharge + contrastFee;
    }
}
