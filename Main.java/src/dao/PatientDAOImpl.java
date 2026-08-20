package dao;
import model.Patient;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PatientDAOImpl implements PatientDAO {
//ADD PATIENT
    public void addPatient(Patient patient){
        String sql="INSERT INTO patients VALUES (?,?,?,?,?)";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
            ){
            ps.setInt(1,patient.getPatientId());
            ps.setString(2,patient.getPatientName());
            ps.setInt(3,patient.getAge());
            ps.setString(4,patient.getGender());
            ps.setString(5, patient.getDisease());

            int row=ps.executeUpdate();
            if(row>0){
                System.out.println("DONE..");
            }

        } catch (SQLException e) {
            System.out.println(e);
        }
    }
//READ PATIENT
    public void readPatient(){
        String sql = "SELECT * FROM patients";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs=ps.executeQuery()
        ) {
            while(rs.next()){
                System.out.println(rs.getInt("patientId"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getInt("age"));
                System.out.println(rs.getString("gender"));
                System.out.println(rs.getString("disease"));
            }
            rs.close();
        }catch(SQLException e){
            System.out.println(e);
        }
    }
//UPDATE PATIENTS
    public void updatePatient(Patient patient){
        String sql ="UPDATE patients SET name=?,age=?,gender=?,disease=? WHERE patientId=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1,patient.getPatientName());
            ps.setInt(2,patient.getAge());
            ps.setString(3,patient.getGender());
            ps.setString(4,patient.getDisease());
            ps.setInt(5,patient.getPatientId());
            int rows=ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Patient details updated:)");
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }

    public void deletePatient(int patientId){
        String sql ="DELETE FROM patients WHERE patientId=?";
        try(Connection con= DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1,patientId);
            int rows=ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Patient deleted successfully..");
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }

    public boolean patientExists(int patientId){
        String sql ="SELECT patientId FROM patients WHERE patientId=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1,patientId);

            try(ResultSet rs =ps.executeQuery()){
                return rs.next();
            }

        }catch (SQLException e){
            System.out.println(e);
        }
        return false;
    }
}
