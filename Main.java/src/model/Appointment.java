package model;

import java.sql.Date;

public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private Date appointmentDate;

    public Appointment(int patientId,int doctorId,Date appointmentDate,int appointmentId){
        this.appointmentId=appointmentId;
        this.patientId=patientId;
        this.doctorId=doctorId;
        this.appointmentDate=appointmentDate;
    }

    public int getAppointmentId(){
        return appointmentId;
    }
    public int getPatientId(){
        return patientId;
    }
    public int getDoctorId(){
        return doctorId;
    }
    public Date getAppointmentDate(){
        return appointmentDate;
    }
}
