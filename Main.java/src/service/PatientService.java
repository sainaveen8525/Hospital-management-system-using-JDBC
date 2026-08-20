package service;

import dao.PatientDAOImpl;
import model.Patient;

public class PatientService {
    private PatientDAOImpl patientDAO =new PatientDAOImpl();

    public void addPatient(Patient patient){
        if (patient.getAge()<=0){
            System.out.println("Invalid age");
            return;
        }
        if(patientDAO.patientExists(patient.getPatientId())){
            System.out.println("Patient ID already exists..");
        }
        patientDAO.addPatient(patient);
    }
    public void readPatient(){
        patientDAO.readPatient();
    }
    public void updatePatient(Patient patient){
        patientDAO.updatePatient(patient);
    }
    public void deletePatient(int patientId){
        patientDAO.deletePatient(patientId);
    }
}
