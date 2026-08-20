package dao;
import model.Appointment;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AppointmentDAOImpl implements AppointmentDAO{
    //CREATE APPOINTMENT
    public void addAppointment(Appointment appointment){
        String sql="INSERT INTO appointment VALUES(?,?,?,?)";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql)
            ){
            ps.setInt(1,appointment.getAppointmentId());
            ps.setInt(2,appointment.getPatientId());
            ps.setInt(3,appointment.getDoctorId());
            ps.setDate(4,appointment.getAppointmentDate());
            int rows=ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Appointment booked...");
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }
    //UPDATE APPOINTMENT
    public void updateAppointment(Appointment appointment){
        String sql ="UPDATE appointment SET patientId=?,doctor_id=?,appointment_date=? WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1,appointment.getPatientId());
            ps.setInt(2,appointment.getDoctorId());
            ps.setDate(3,appointment.getAppointmentDate());
            ps.setInt(4,appointment.getAppointmentId());
            int rows=ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Appointment booked...");
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }
    //VIEW APPOINTMENT
    public void viewAppointment(){
        String sql ="select appointment_id,p.name as p_name ,d.name as d_name,disease,appointment_date from appointment a join patients p on a.patientId = p.patientId join doctors d on a.doctor_id=d.doctor_id";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps=con.prepareStatement(sql);
            ResultSet rs =ps.executeQuery();
        ){
            while(rs.next()){
                System.out.println("------------------------------------------");
                System.out.println("Appointment ID: "+rs.getInt("appointment_id"));
                System.out.println("Patient Name: "+rs.getString("p_name"));
                System.out.println("Doctor Name: "+rs.getString("d_name"));
                System.out.println("Disease: "+rs.getString("disease"));
                System.out.println("Appointment date: "+rs.getDate("appointment_date"));
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }
    //DELETE APPOINTMENT
    public void deleteAppointment(int appointmentId){
        String sql ="DELETE FROM appointment WHERE appointment_id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps= con.prepareStatement(sql);
            ){
            ps.setInt(1,appointmentId);
            int rows=ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Appointment deleted successfully");
            }

        }catch (SQLException e){
            System.out.println(e);
        }
    }
    public boolean appointmentExists(int appointmentId){
        String sql ="SELECT appointment_id FROM appointment WHERE appointment_id=?";
        try(Connection con =DBConnection.getConnection();
            PreparedStatement ps =con.prepareStatement(sql)
            ){
            ps.setInt(1,appointmentId);
            try(ResultSet rs =ps.executeQuery()){
                return rs.next();
            }
        }catch (SQLException e){
            System.out.println(e);
        }
        return false;
    }
}
