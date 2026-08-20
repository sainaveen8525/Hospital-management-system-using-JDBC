package dao;
import model.*;

public interface AppointmentDAO {
    void addAppointment(Appointment appointment);

    void updateAppointment(Appointment appointment);

    void viewAppointment();

    void deleteAppointment(int appointmentId);

    boolean appointmentExists(int appointmentId);


}
