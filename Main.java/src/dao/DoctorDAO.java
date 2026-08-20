package dao;
import model.Doctor;
public interface DoctorDAO {
    void addDoctor(Doctor doctor);

    void readDoctor();

    void updateDoctor(Doctor doctor);

    void deleteDoctor(int doctorId);

    boolean doctorExists(int doctorId);
}
