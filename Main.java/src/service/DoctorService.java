package service;

import dao.DoctorDAOImpl;
import model.Doctor;

public class DoctorService {
    private DoctorDAOImpl doctorDAO = new DoctorDAOImpl();

    public void addDoctor(Doctor doctor){
        if (doctor.getDoctorId()<=0){
            System.out.println("Enter valid ID");
            return;
        }

        if (doctorDAO.doctorExists(doctor.getDoctorId())){
            System.out.println("Doctor ID already exists");
            return;
        }
        doctorDAO.addDoctor(doctor);
    }
    public void readDoctor(){
        doctorDAO.readDoctor();
    }
    public void updateDoctor(Doctor doctor){
        doctorDAO.updateDoctor(doctor);
    }
    public void deleteDoctor(int doctorId){
        doctorDAO.deleteDoctor(doctorId);
    }
}
