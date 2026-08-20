import model.*;
import service.*;

import java.sql.Date;
import java.util.Scanner;

class Main{
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);

        PatientService patientService =new PatientService();
        DoctorService doctorService =new DoctorService();
        AppointmentService appointmentService=new AppointmentService();

        int choice;

        do{
            System.out.println("------------HOSPITAL MANAGEMENT SYSTEM------------");
            System.out.println("1.Add patient");
            System.out.println("2.View patients");
            System.out.println("3.Update patients");
            System.out.println("4.Delete patients");
            System.out.println();
            System.out.println("5.Add doctor");
            System.out.println("6.View doctors");
            System.out.println("7.Update doctors");
            System.out.println("8.Delete doctors");
            System.out.println();
            System.out.println("9.Book appointment");
            System.out.println("10.View appointments");
            System.out.println("11.Update appointment");
            System.out.println("12.Delete appointment");
            System.out.println("13.Exit");
            System.out.println("------------------------------------------");
            System.out.println("Enter your choice:");
            choice= sc.nextInt();
            sc.nextLine();

            switch (choice){
                case 1:
                    System.out.println("Enter patient ID(new):" );
                    int patientId = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter patient name: ");
                    String name =sc.nextLine();
                    System.out.println("Enter patient age: ");
                    int age =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter patient gender: ");
                    String gender =sc.nextLine();
                    System.out.println("Enter patient disease: ");
                    String disease = sc.nextLine();
                    Patient patient=new Patient(name,age,gender,disease,patientId);
                    patientService.addPatient(patient);
                    break;

                case 2:
                    patientService.readPatient();
                    break;

                case 3:
                    System.out.println("Enter the patient ID to update: ");
                    int patientID =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter patient name: ");
                    String newName =sc.nextLine();
                    System.out.println("Enter patient age: ");
                    int newAge =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter patient gender :");
                    String newGender = sc.nextLine();
                    System.out.println("enter patient disease :");
                    String newDisease = sc.nextLine();
                    Patient patient1 = new Patient(newName,newAge,newGender,newDisease,patientID);
                    patientService.updatePatient(patient1);
                    break;

                case 4:
                    System.out.println("Enter patient ID to delete: ");
                    int dPatientId =sc.nextInt();
                    sc.nextLine();
                    patientService.deletePatient(dPatientId);
                    break;

                case 5:
                    System.out.println("Enter doctor ID: ");
                    int doctorId=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter doctor name: ");
                    String doctorName =sc.nextLine();
                    System.out.println("Enter doctor's years of expireance: ");
                    int doctorExp = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter doctor gender: ");
                    String doctorGender = sc.nextLine();
                    System.out.println("Enter doctor's specialization: ");
                    String doctorSpecialization =sc.nextLine();
                    Doctor doctor=new Doctor(doctorName,doctorExp,doctorGender,doctorSpecialization,doctorId);
                    doctorService.addDoctor(doctor);
                    break;

                case 6:
                    doctorService.readDoctor();
                    break;

                case 7:
                    System.out.println("Enter the doctor ID to update: ");
                    int dId=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter doctor name: ");
                    String doctorNewName =sc.nextLine();
                    System.out.println("Enter doctor's years of expireance: ");
                    int doctorNewExp = sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter doctor gender: ");
                    String doctorNewGender = sc.nextLine();
                    System.out.println("Enter doctor's specialization: ");
                    String doctorNewSpc=sc.nextLine();
                    Doctor doctor1=new Doctor(doctorNewName,doctorNewExp,doctorNewGender,doctorNewSpc,dId);
                    doctorService.updateDoctor(doctor1);
                    break;

                case 8:
                    System.out.println("Enter doctor ID to delete: ");
                    int deleteDoctor = sc.nextInt();
                    sc.nextLine();
                    doctorService.deleteDoctor(deleteDoctor);
                    break;

                case 9:
                    System.out.println("Enter patient ID: ");
                    int apoPatient=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter doctor ID: ");
                    int apoDoctor =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Date of appointment: ");
                    String apoDate = sc.nextLine();
                    System.out.println("Enter appointment ID");
                    int apoID =sc.nextInt();
                    sc.nextLine();
                    Appointment appointment = new Appointment(apoPatient,apoDoctor,Date.valueOf(apoDate),apoID);
                    appointmentService.addAppointment(appointment);
                    break;

                case 10:
                    appointmentService.viewAppointment();
                    break;

                case 11:
                    System.out.println("Enter patient ID: ");
                    int apoPatient1=sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter doctor ID: ");
                    int apoDoctor1 =sc.nextInt();
                    sc.nextLine();
                    System.out.println("Enter Date of appointment: ");
                    String apoDate1= sc.nextLine();
                    System.out.println("Enter appointment ID");
                    int apoID1 =sc.nextInt();
                    sc.nextLine();
                    Appointment appointment1 =new Appointment(apoPatient1,apoDoctor1,Date.valueOf(apoDate1),apoID1);
                    appointmentService.updateAppointment(appointment1);
                    break;

                case 12:
                    System.out.println("Enter appointment ID to delete: ");
                    int delApo =sc.nextInt();
                    sc.nextLine();
                    appointmentService.deleteAppointment(delApo);
                    break;

                case 13:
                    System.out.println("Exiting...........");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }while ( choice != 13);
        sc.close();
    }
}






