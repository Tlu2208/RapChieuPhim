package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;

public class dao_HoaDon {
    private ArrayList<HoaDon> list;
    private dao_NhanVien dsNhanVien;
    private DSKhachHang dsKhachHang;

    public dao_HoaDon(dao_NhanVien dsNV, DSKhachHang dsKH) {
        list = new ArrayList<>();
        this.dsNhanVien = dsNV;
        this.dsKhachHang = dsKH;
        loadFromDB();
    }

    public ArrayList<HoaDon> getList() {
        return list;
    }

    // Load danh sách hóa đơn từ database
    private void loadFromDB() {
        try {
            Connection con = ConnectDB.getInstance().getConnection();
            String sql = "SELECT maHoaDon, maNV, maKH, ngayLap, tongTien, trangThai FROM HoaDon";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                HoaDon hd = new HoaDon();
                hd.setMaHoaDon(rs.getString("maHoaDon"));

                // Lấy NhanVien và KhachHang từ các DAO tương ứng
                String maNV = rs.getString("maNV");
                String sqlNV = "SELECT maNV, hoTen, ngaySinh, gioiTinh, email, soDienThoai FROM NhanVien WHERE maNV = ?";
                try (PreparedStatement psNV = con.prepareStatement(sqlNV)) {
                    psNV.setString(1, maNV);
                    ResultSet rsNV = psNV.executeQuery();
                    if(rsNV.next()) {
                        NhanVien nv = new NhanVien();
                        nv.setMaNV(rsNV.getString("maNV"));
                        nv.setHoTen(rsNV.getNString("hoTen"));
                        nv.setEmail(rsNV.getString("email"));
                        nv.setSdt(rsNV.getString("soDienThoai"));
                        nv.setNgaySinh(rsNV.getDate("ngaySinh"));
                        nv.setGioiTinh(rsNV.getString("gioiTinh"));
                        hd.setNhanVien(nv);
                    }
                }
                String maKH = rs.getString("maKH");
                KhachHang kh = dsKhachHang.getByMaKH(maKH);
                hd.setKhachHang(kh);
                hd.setNgayLap(rs.getTimestamp("ngayLap").toLocalDateTime());
                hd.setTongTien(rs.getInt("tongTien"));
                hd.setTrangThai(rs.getString("trangThai"));

                list.add(hd);
            }
            rs.close();
            ps.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    // Tìm hóa đơn theo mã
    public HoaDon getByMaHD(String maHD) {
        for(HoaDon hd : list) {
            if(hd.getMaHoaDon().equalsIgnoreCase(maHD)) {
                return hd;
            }
        }
        return null;
    }
    
    public String layMaHDTiepTheo() {
        String sql = "SELECT MAX(maHoaDon) AS maxHD FROM HoaDon";
        
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                String maxHD = rs.getString("maxHD");

                if (maxHD == null) {
                    return "HD001";
                }

                // Lấy phần số phía sau HD
                int number = Integer.parseInt(maxHD.substring(2));

                // Tăng 1 đơn vị
                number++;

                // Format lại thành HDXYZ (3 chữ số)
                return String.format("HD%03d", number);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }


    // Thêm hóa đơn mới vào DB, ArrayList
    public boolean addHoaDon(HoaDon hd) {
        try {
            Connection con = ConnectDB.getInstance().getConnection();
            String sql = "INSERT INTO HoaDon(maHoaDon, maNV, maKH, ngayLap, tongTien, trangThai) "
                       + "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, hd.getMaHoaDon());
            ps.setString(2, hd.getNhanVien().getMaNV());
            ps.setString(3, hd.getKhachHang().getMaKH());
            ps.setObject(4, hd.getNgayLap());
            ps.setInt(5, hd.getTongTien());
            ps.setString(6, hd.getTrangThai());

            int row = ps.executeUpdate();


            if(row > 0) {
                list.add(hd);
                return true;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}
