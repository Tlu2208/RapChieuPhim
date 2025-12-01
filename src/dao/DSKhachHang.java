package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.KhachHang;

public class DSKhachHang {
    private ArrayList<KhachHang> list;

    public DSKhachHang() {
        list = new ArrayList<>();
        loadFromDB(); 
    }
    
    public KhachHang findSdt(String sdt) {
    	for(KhachHang i : list)
    		if(sdt.equalsIgnoreCase(i.getSdt().trim()))
    			return i;
    	return null;
    }
    
    public KhachHang getByMaKH(String maKH) {
    	for(KhachHang i : list)
    		if(maKH.equalsIgnoreCase(i.getMaKH().trim()))
    			return i;
    	return null;
    }

    // Lấy toàn bộ danh sách khách hàng
    public ArrayList<KhachHang> getList() {
        return list;
    }

    // Load dữ liệu từ bảng KhachHang
    private void loadFromDB() {
        try {
            Connection con = ConnectDB.getInstance().getConnection();
            String sql = "SELECT maKH, tenKH, sdt, gioiTinh FROM KhachHang";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                KhachHang kh = new KhachHang();
                kh.setMaKH(rs.getString("maKH"));
                kh.setTenKH(rs.getString("tenKH"));
                kh.setSdt(rs.getString("sdt"));
                kh.setGioiTinh(rs.getString("gioiTinh"));
                list.add(kh);
            }

        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Tìm khách hàng theo SDT, trả về null nếu không tồn tại
    public KhachHang getBySDT(String sdt) {
        for(KhachHang kh : list) {
            if(kh.getSdt() != null && kh.getSdt().equals(sdt)) {
                return kh;
            }
        }
        return null;
    }

    // Thêm khách hàng mới vào DB và danh sách
    public boolean addKhachHang(KhachHang kh) {
        try {
            Connection con = ConnectDB.getInstance().getConnection();
            String sql = "INSERT INTO KhachHang(maKH, tenKH, sdt, gioiTinh) VALUES (?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, kh.getMaKH());
            ps.setString(2, kh.getTenKH());
            ps.setString(3, kh.getSdt());
            ps.setString(4, kh.getGioiTinh());
            int row = ps.executeUpdate();


            if(row > 0) {
                list.add(kh); // thêm vào danh sách cục bộ
                return true;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
