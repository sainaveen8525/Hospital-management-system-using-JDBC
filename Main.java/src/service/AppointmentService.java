package service;

import model.*;
import dao.*;

public class AppointmentService {
    private AppointmentDAOImpl appointmentDAO = new AppointmentDAOImpl();
    private DoctorDAOImpl doctorDAO =new DoctorDAOImpl();
    private PatientDAOImpl patientDAO =new PatientDAOImpl();

    public void addAppointment(Appointment appointment){
        if (appointment.getAppointmentId()<=0){
            System.out.println("Enter valid appointment ID..");
            return;
        }
        if (appointmentDAO.appointmentExists(appointment.getAppointmentId())){
            System.out.println("Appointment ID already exists....");
            return;
        }
        if (!doctorDAO.doctorExists(appointment.getDoctorId())){
            System.out.println("Doctor ID does not exists");
            return;
        }
        if (!patientDAO.patientExists(appointment.getPatientId())){
            System.out.println("Patient ID does not exists");
            return;
        }
        appointmentDAO.addAppointment(appointment);
    }
    public void updateAppointment(Appointment appointment){
        appointmentDAO.updateAppointment(appointment);
    }
    public void viewAppointment(){
        appointmentDAO.viewAppointment();
    }
    public void deleteAppointment(int appointmentId){
        appointmentDAO.deleteAppointment(appointmentId);
    }
}
