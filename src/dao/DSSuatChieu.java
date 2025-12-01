package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.SuatChieu;

public class DSSuatChieu {
    ArrayList<SuatChieu> list;

    public DSSuatChieu() {
        list = new ArrayList<SuatChieu>();
        loadSuatChieu();
    }

    private void loadSuatChieu() {
        try {
            ConnectDB.getInstance();
            Connection con = ConnectDB.getConnection();
            String sql = "SELECT * FROM SuatChieu";
            try (Statement state = con.createStatement();
                 ResultSet rs = state.executeQuery(sql)) {

                while (rs.next()) {
                    String maSuatChieu = rs.getString("maSuatChieu");
                    java.time.LocalDate ngayChieu = rs.getObject("ngayChieu", java.time.LocalDate.class);
                    java.time.LocalTime gioChieu = rs.getObject("gioChieu", java.time.LocalTime.class);
                    String maPhim = rs.getString("maPhim");
                    String maPhong = rs.getString("maPhong");

                    SuatChieu s = new SuatChieu(maSuatChieu, ngayChieu, gioChieu, maPhim, maPhong);
                    list.add(s);
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //Tạo suất chiếu
    public void taoSlotSuatChieu(Connection con, String maPhong, LocalDate ngay) throws SQLException {
        LocalTime[] gio = { LocalTime.of(9, 0), LocalTime.of(13, 0), LocalTime.of(17, 0) ,LocalTime.of(19, 0), LocalTime.of(21, 0), LocalTime.of(23, 0)};

        String checkSql = "SELECT 1 FROM SuatChieu WHERE maSuatChieu = ?";
        String insertSql = "INSERT INTO SuatChieu(maSuatChieu, ngayChieu, gioChieu, maPhim, maPhong) VALUES(?,?,?,?,?)";

        for (LocalTime g : gio) {
        	String datePart = ngay.toString().replace("-", ""); // yyyyMMdd
            String timePart = g.toString().replace(":", "");    // HHmmss or HHmm
            // nếu muốn HHmm chỉ lấy substring:
            if (timePart.length() >= 4) timePart = timePart.substring(0,4);
            String maSuat = "sc_" + maPhong + "_" + datePart + "_" + timePart;

            // kiểm tra tồn tại trước khi insert
            boolean exists = false;
            try (PreparedStatement psCheck = con.prepareStatement(checkSql)) {
                psCheck.setString(1, maSuat);
                try (ResultSet rs = psCheck.executeQuery()) {
                    if (rs.next()) {
                        exists = true;
                    }
                }
            }

            if (exists) {
                boolean inList = list.stream().anyMatch(s -> maSuat.equalsIgnoreCase(s.getMaSuatChieu()));
                if (!inList) {
                    SuatChieu sc = new SuatChieu(maSuat, ngay, g, null, maPhong);
                    list.add(sc);
                }
                continue;
            }

            try (PreparedStatement ps = con.prepareStatement(insertSql)) {
                ps.setString(1, maSuat);
                ps.setObject(2, ngay);
                ps.setObject(3, g);
                ps.setNull(4, java.sql.Types.VARCHAR);
                ps.setString(5, maPhong);
                ps.executeUpdate();
            }

            // sau khi insert thành công, thêm vào ds
            boolean inListAfter = list.stream().anyMatch(s -> maSuat.equalsIgnoreCase(s.getMaSuatChieu()));
            if (!inListAfter) {
                SuatChieu sc = new SuatChieu(maSuat, ngay, g, null, maPhong);
                list.add(sc);
            }
        }
    }

    public void taoSlotTatCaPhong(Connection con, ArrayList<String> dsPhong, LocalDate ngay) throws SQLException {
        for (String maPhong : dsPhong) {
            try {
                taoSlotSuatChieu(con, maPhong, ngay);
            } catch (SQLException ex) {
                System.err.println("Lỗi khi tạo slot cho phòng " + maPhong + " : " + ex.getMessage());
            }
        }
    }

//tạo suất chiếu mặc định cho tất cả phòng
    public void taoSlotHomNayChoTatCaPhong() {
        ConnectDB.getInstance();
        try (Connection con = ConnectDB.getConnection()) {
            if (con == null || con.isClosed()) {
                System.err.println("taoSlotHomNayChoTatCaPhong: Connection null/closed");
                return;
            }
            ArrayList<String> dsPhong = new ArrayList<>();
            String q = "SELECT maPhong FROM PhongChieu";
            try (Statement st = con.createStatement(); ResultSet rs = st.executeQuery(q)) {
                while (rs.next()) {
                    dsPhong.add(rs.getString("maPhong"));
                }
            }

            LocalDate today = LocalDate.now();
            taoSlotTatCaPhong(con, dsPhong, today);

        } catch (SQLException ex) {
            ex.printStackTrace();
        }
    }

    public ArrayList<SuatChieu> getList() {
        return list;
    }
}
