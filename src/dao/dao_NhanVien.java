package dao;

import java.sql.Statement;
import java.time.LocalDate;
import java.sql.*;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.NhanVien;

public class dao_NhanVien {
    ArrayList<NhanVien> list;
    public dao_NhanVien() {
    	list = new ArrayList<NhanVien>();
    	try {
			ConnectDB.getInstance();
			Connection con = ConnectDB.getConnection();
			String sql = "SELECT * from nhanVien";
			Statement state = con.createStatement();
			ResultSet rs = state.executeQuery(sql);
			while(rs.next()) {
				String maNV = rs.getString(1);
				String hoTen = rs.getString(2);
				java.sql.Date sqlDate = rs.getDate("ngaySinh");
				String gioiTinh = rs.getString(4);
				String email = rs.getString(5);
				String sdt = rs.getString(6);
				NhanVien nv = new NhanVien(maNV, hoTen, sqlDate, gioiTinh, email, sdt);
				list.add(nv);
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
    }
    

    // Lấy maNV từ email
    public String layMaNVTheoEmail(String email) {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            System.out.println("DAO DEBUG: con = " + con);
            if (con != null) {
                try {
                    System.out.println("DAO DEBUG: URL = " + con.getMetaData().getURL());
                    System.out.println("DAO DEBUG: User = " + con.getMetaData().getUserName());
                } catch (SQLException ex) { ex.printStackTrace(); }
            }
            String sql = "SELECT maNV FROM NhanVien WHERE email = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, email);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                String maNV = rs.getString("maNV");

                return maNV;
            }
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // Lấy maNV tiếp theo
    private String layMaNVTiepTheo() {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT MAX(CAST(SUBSTRING(maNV, 3, LEN(maNV)) AS INT)) AS maxNum FROM NhanVien WHERE maNV LIKE 'NV%'";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            int maxNum = 0;
            if (rs.next()) {
                maxNum = rs.getInt("maxNum");
            }
            
            return "NV" + String.format("%02d", maxNum + 1);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return "NV01";
    }

    // Lưu hoặc cập nhật nhân viên
    public boolean luuNhanVien(NhanVien nv) {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            
            String checkSql = "SELECT COUNT(*) FROM NhanVien WHERE email = ?";
            PreparedStatement checkPs = con.prepareStatement(checkSql);
            checkPs.setString(1, nv.getEmail());
            ResultSet rs = checkPs.executeQuery();
            rs.next();
            int count = rs.getInt(1);
            
            if (count > 0) {
                // UPDATE nếu email đã tồn tại
                String updateSql = "UPDATE NhanVien SET hoTen=?, ngaySinh=?, gioiTinh=?, soDienThoai=? WHERE email=?";
                PreparedStatement ps = con.prepareStatement(updateSql);
                ps.setString(1, nv.getHoTen());
                ps.setDate(2, nv.getNgaySinh());
                ps.setString(3, nv.getGioiTinh());
                ps.setString(4, nv.getSdt());
                ps.setString(5, nv.getEmail());
                
                int n = ps.executeUpdate();
                return n > 0;
            } else {
                // INSERT nếu email chưa tồn tại
                String maNV = layMaNVTiepTheo();
                String insertSql = "INSERT INTO NhanVien VALUES(?,?,?,?,?,?)";
                PreparedStatement ps = con.prepareStatement(insertSql);
                ps.setString(1, maNV);
                ps.setString(2, nv.getHoTen());
                ps.setDate(3, nv.getNgaySinh());
                ps.setString(4, nv.getGioiTinh());
                ps.setString(5, nv.getEmail());
                ps.setString(6, nv.getSdt());
                
                int n = ps.executeUpdate();
                return n > 0;
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // Lấy thông tin nhân viên theo email
    public NhanVien layThongTinNhanVienTheoEmail(String email) {
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            ConnectDB.getInstance();
            con = ConnectDB.getConnection();
            if (con == null || con.isClosed()) {
                System.err.println("layThongTinNhanVienTheoEmail: Connection null/closed");
                return null;
            }
            String sql = "SELECT maNV, hoTen, ngaySinh, gioiTinh, email, soDienThoai FROM NhanVien WHERE email = ?";
            ps = con.prepareStatement(sql);
            ps.setString(1, email);
            rs = ps.executeQuery();
            if (rs.next()) {
                NhanVien nv = new NhanVien();
                nv.setMaNV(rs.getString("maNV"));
                nv.setHoTen(rs.getString("hoTen"));
                nv.setNgaySinh(rs.getDate("ngaySinh"));
                nv.setGioiTinh(rs.getString("gioiTinh"));
                nv.setEmail(rs.getString("email"));
                nv.setSdt(rs.getString("soDienThoai"));
                return nv;
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ex) {}
            try { if (ps != null) ps.close(); } catch (Exception ex) {}
            // không đóng connection ở đây nếu ConnectDB quản lý connection chung
        }
        return null;
    }

}