package dao;

import java.sql.*;
import connectDB.ConnectDB;

public class dao_DoiMatKhau {
    
    public dao_DoiMatKhau() {
    }

    public boolean kiemTraMatKhauCu(String email, String mkCu) {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();

            String sql = "SELECT COUNT(*) AS total FROM TaiKhoan WHERE email = ? AND matKhau = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ps.setString(2, mkCu);

            ResultSet rs = ps.executeQuery();

            int count = 0;
            if (rs.next()) {
                count = rs.getInt("total");
            }

            rs.close();
            ps.close();

            return count > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    public boolean doiMatKhau(String email, String mkMoi) {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            String sql = "UPDATE TaiKhoan SET matKhau = ? WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, mkMoi);
            ps.setString(2, email);
            
            int n = ps.executeUpdate();
            ps.close();
            
            return n > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public String layMatKhauHienTai(String email) {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT matKhau FROM TaiKhoan WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                String mk = rs.getString("matKhau");
                ps.close();
                return mk;
            }
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }
}