package model;

public class Patient {
    private int patientId;
    private String patientName;
    private int age;
    private String gender;
    private String disease;

    public Patient(String patientName, int age, String gender, String disease,int patientId){
        this.patientId=patientId;
        this.patientName= patientName;
        this.age=age;
        this.gender=gender;
        this.disease=disease;
    }
    public int getPatientId(){
        return patientId;
    }
    public String getPatientName() {
        return patientName;
    }
    public int getAge() {
        return age;
    }
    public String getGender() {
        return gender;
    }
    public String getDisease() {
        return disease;
    }
}
