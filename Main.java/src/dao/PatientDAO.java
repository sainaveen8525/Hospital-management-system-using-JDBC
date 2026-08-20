package dao;
import model.Patient;

public interface PatientDAO {
    void addPatient(Patient patient);

    void readPatient();

    void updatePatient(Patient patient);

    void deletePatient(int patientId);

    boolean patientExists(int patientId);
}
