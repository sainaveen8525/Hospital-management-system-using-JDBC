package dao;
import model.Doctor;
import util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DoctorDAOImpl implements DoctorDAO{
    //ADD DOCTOR
    public void addDoctor(Doctor doctor){
        String sql = "INSERT INTO doctors VALUES (?,?,?,?,?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1,doctor.getDoctorId());
            ps.setString(2,doctor.getName());
            ps.setInt(3,doctor.getExpireance());
            ps.setString(4,doctor.getGender());
            ps.setString(5,doctor.getSpecialization());

            int rows =ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Doctor details added successfully..");
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    //READ DOCTOR
    public void readDoctor(){
        String sql="SELECT * FROM doctors";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs =ps.executeQuery()
        ){
            while(rs.next()){
                System.out.println(rs.getInt("doctor_id"));
                System.out.println(rs.getString("name"));
                System.out.println(rs.getInt("expireance"));
                System.out.println(rs.getString("gender"));
                System.out.println(rs.getString("specialization"));
            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
    //UPDATE DOCTOR
    public void updateDoctor(Doctor doctor){
        String sql ="UPDATE doctors SET name=?,expireance=?,gender=?,specialization=? WHERE id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setString(1,doctor.getName());
            ps.setInt(2,doctor.getExpireance());
            ps.setString(3,doctor.getGender());
            ps.setString(4,doctor.getSpecialization());
            ps.setInt(5,doctor.getDoctorId());
            int rows= ps.executeUpdate();
            if (rows>0){
                System.out.println("Updated successfully...");
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }
    //DELETE DOCTOR
    public void deleteDoctor(int doctorId){
        String sql="DELETE FROM doctors WHERE doctor_id=?";
        try(Connection con= DBConnection.getConnection();
            PreparedStatement ps =con.prepareStatement(sql)
        ){
            ps.setInt(1,doctorId);
            int rows = ps.executeUpdate();
            if(rows>0){
                System.out.println("model.Doctor deleted successfully");
            }
        }catch (SQLException e){
            System.out.println(e);
        }
    }
    public boolean doctorExists(int doctorId){
        String sql ="SELECT doctor_id FROM doctors WHERE doctor_id=?";
        try(Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql)
        ){
            ps.setInt(1,doctorId);
            try(ResultSet rs= ps.executeQuery()){
                return rs.next();

            }
        }catch (SQLException e){
            System.out.println(e);
        }
        return false;
    }
}
