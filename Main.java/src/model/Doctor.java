package model;

public class Doctor {
    private int doctorId;
    private String name;
    private int expireance;
    private String gender;
    private String specialization;

    public Doctor(String name,int expireance,String gender,String specialization ,int doctorId){
        this.doctorId=doctorId;
        this.name=name;
        this.expireance=expireance;
        this.gender=gender;
        this.specialization=specialization;
    }

    public int getDoctorId(){
        return doctorId;
    }
    public String getName(){
        return name;
    }
    public int getExpireance() {
        return expireance;
    }
    public String getGender() {
        return gender;
    }
    public String getSpecialization() {
        return specialization;
    }
}
