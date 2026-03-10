/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
/**
 *
 * @author LENOVO
 */
public class NhanSu {

    public class DatabaseConnector {
    private static final String DB_URL = "jdbc:mysql://localhost:88/quanlinhansu";
    private static final String USER = "root";
    private static final String PASSWORD = "123456789";

    public static Connection getConnection() {
        Connection connection = null;
        try {
            connection = DriverManager.getConnection(DB_URL, USER, PASSWORD);
        } catch (SQLException ex) {
            Logger.getLogger(DatabaseConnector.class.getName()).log(Level.SEVERE, null, ex);
        }
        return connection;
    }
}
   private int mahoso;
   private String hoten, gioitinh, sdt, diachi, chucvu, ngaysinh;
   
//   private Date ngaysinh;
   
   public NhanSu() {
    }
   
   public NhanSu(int mahoso, String hoten, String ngaysinh, String gioitinh, String sdt, String diachi, String chucvu)
   {
       this.mahoso = mahoso;
       this.hoten = hoten;
       this.ngaysinh = ngaysinh;
       this.gioitinh = gioitinh;
       this.sdt = sdt;
       this.diachi = diachi;
       this.chucvu = chucvu;
   }          

    public int getMahoso() {
        return mahoso;
    }

    public void setMahoso(int mahoso) {
        this.mahoso = mahoso;
    }
   
    

    public String getHoten() {
        return hoten;
    }

    public void setHoten(String hoten) {
        this.hoten = hoten;
    }

    public String getGioitinh() {
        return gioitinh;
    }

    public void setGioitinh(String gioitinh) {
        this.gioitinh = gioitinh;
    }

    public String getSodienthoai() {
        return sdt;
    }

    public void setSodienthoai(String sodienthoai) {
        this.sdt = sodienthoai;
    }

    public String getDiachi() {
        return diachi;
    }

    public void setDiachi(String diachi) {
        this.diachi = diachi;
    }

    public String getChucvu() {
        return chucvu;
    }

    public void setChucvu(String chucvu) {
        this.chucvu = chucvu;
    }

    public String getNgaysinh() {
        return ngaysinh;
    }
    

    public void setNgaysinh(String ngaysinh) {
        this.ngaysinh = ngaysinh;
    }
    
    
    public static List<NhanSu> danhSachNhanSu() {
        List<NhanSu> dsns = new ArrayList<>();
        Connection connection = null;
        Statement statement = null;
        
        try {
            connection = DatabaseConnector.getConnection();
            String sql = "SELECT * FROM nhansu";
            statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);
            
            while (resultSet.next()) {                
                NhanSu ns = new NhanSu(resultSet.getInt("mahoso"), 
                        resultSet.getString("hoten"),
                        resultSet.getString("ngaysinh"),
                        resultSet.getString("gioitinh"), 
                        resultSet.getString("sdt"), 
                        resultSet.getString("diachi"),
                        resultSet.getString("chucvu"));
                dsns.add(ns);
            }
        } catch (SQLException ex) {
            Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
        } 
        return dsns;
    }
    
    public static void themNhanSu(NhanSu ns) {
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DatabaseConnector.getConnection();
            String sql = "INSERT INTO nhansu(mahoso, hoten, ngaysinh, gioitinh, sdt, diachi,chucvu) VALUES (?, ?, ?, ?, ?, ?, ?)";
            statement = connection.prepareStatement(sql);
            statement.setInt(1, ns.getMahoso());
            statement.setString(2, ns.getHoten());
            statement.setString(3, ns.getNgaysinh());
//            statement.setDate(2, (java.sql.Date) ns.getNgaysinh());
            statement.setString(4, ns.getGioitinh());
            statement.setString(5, ns.getSodienthoai());
            statement.setString(6, ns.getDiachi());
            statement.setString(7, ns.getChucvu());
            
            statement.execute();
        } catch (SQLException ex) {
            Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    
    public static void suaNhanSu(NhanSu ns) {
    Connection connection = null;
    PreparedStatement statement = null;
    ResultSet resultSet = null;

    try {
        connection = DatabaseConnector.getConnection();
        String sql = "UPDATE nhansu SET hoten=?, ngaysinh=?, gioitinh=?, sdt=?, diachi=?, chucvu=? WHERE mahoso=?";
        statement = connection.prepareStatement(sql);

        statement.setString(1, ns.getHoten());
        statement.setString(2, ns.getNgaysinh());
        statement.setString(3, ns.getGioitinh());
        statement.setString(4, ns.getSodienthoai());
        statement.setString(5, ns.getDiachi());
        statement.setString(6, ns.getChucvu());
        statement.setInt(7, ns.getMahoso());

        statement.execute();
    } catch (SQLException ex) {
        Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        dongKetNoi(connection, statement);
    }
}
    public static List<NhanSu> timKiemTheoHoTen(String hoten) {
        List<NhanSu> dsns = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DatabaseConnector.getConnection();
            String sql = "SELECT * FROM nhansu WHERE hoten LIKE ?";
            statement = connection.prepareStatement(sql);
            statement.setString(1, "%" + hoten + "%");
            
            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {                
                NhanSu ns = new NhanSu(resultSet.getInt("mahoso"), 
                        resultSet.getString("hoten"),
                        resultSet.getString("ngaysinh"),
                        resultSet.getString("gioitinh"), 
                        resultSet.getString("sdt"), 
                        resultSet.getString("diachi"),
                        resultSet.getString("chucvu"));
                dsns.add(ns);
            }
        } catch (SQLException ex) {
            Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            dongKetNoi(connection, statement);
        }
        return dsns;
    }
     public static List<NhanSu> timKiemTheoMaHoSo(String mahoso) {
        List<NhanSu> dsns = new ArrayList<>();
        Connection connection = null;
        PreparedStatement statement = null;
        
        try {
            connection = DatabaseConnector.getConnection();
            String sql = "SELECT * FROM nhansu WHERE mahoso LIKE ?";
            statement = connection.prepareStatement(sql);
            statement.setString(1, "%" + mahoso + "%");
            
            ResultSet resultSet = statement.executeQuery();
            
            while (resultSet.next()) {                
                NhanSu ns = new NhanSu(resultSet.getInt("mahoso"), 
                        resultSet.getString("hoten"),
                        resultSet.getString("ngaysinh"),
                        resultSet.getString("gioitinh"), 
                        resultSet.getString("sdt"), 
                        resultSet.getString("diachi"),
                        resultSet.getString("chucvu"));
                dsns.add(ns);
            }
        } catch (SQLException ex) {
            Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
        } finally {
            dongKetNoi(connection, statement);
        }
        return dsns;
    }

    public static void xoaNhanSu(int maHoSo) {
    Connection connection = null;
    PreparedStatement statement = null;

    try {
        connection = DatabaseConnector.getConnection();
        String sql = "DELETE FROM nhansu WHERE mahoso=?";
        statement = connection.prepareStatement(sql);
        statement.setInt(1, maHoSo);

        statement.execute();
    } catch (SQLException ex) {
        Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
    } finally {
        ResultSet resultSet = null;
        dongKetNoi(connection, statement);
    }
}
    // Trong lớp NhanSu

   
   


 
    private static void dongKetNoi(Connection connection, Statement statement) {
        if (statement != null) {
            try {
                statement.close();
            } catch (SQLException ex) {
                Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
            }
        }

        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException ex) {
                Logger.getLogger(NhanSu.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
    }
}
