
public class ConsultationService extends MedicalService {

    private String consultationType;
    private double consultationFee;
    private double specialistFee;

    // Constructor
    public ConsultationService(String serviceCode, String patientName,
                               String serviceDate, String consultationType,
                               double consultationFee, double specialistFee) {

        super(serviceCode, patientName, serviceDate);

        this.consultationType = consultationType;
        this.consultationFee = consultationFee;
        this.specialistFee = specialistFee;
    }

    // Calculate consultation service charge
    @Override
    public double calculateCharge() {
        return consultationFee + specialistFee;
    }
}
