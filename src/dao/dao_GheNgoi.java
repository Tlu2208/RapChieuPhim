package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;

import connectDB.ConnectDB;
import entity.GheNgoi;

public class dao_GheNgoi {
    // Số hàng và cột cố định theo yêu cầu
    private static final int DEFAULT_ROWS = 8;   // A..H
    private static final int DEFAULT_COLS = 7;   // 1..6

    public dao_GheNgoi() {
        // Khi khởi tạo DAO, tự động ensure ghế cho các suất đã có phim
        initSeatsForExistingShowtimes();
    }

    private void initSeatsForExistingShowtimes() {
        try {
            ConnectDB.getInstance();
            try (Connection con = ConnectDB.getConnection()) {
                if (con == null) {
                    System.err.println("dao_GheNgoi.init: Connection == null");
                    return;
                }
                String sqlSuat = "SELECT maSuatChieu FROM SuatChieu WHERE maPhim IS NOT NULL";
                try (Statement st = con.createStatement();
                     ResultSet rs = st.executeQuery(sqlSuat)) {

                    while (rs.next()) {
                        String maSuat = rs.getString("maSuatChieu");
                        boolean hasSeats = false;
                        String checkSql = "SELECT TOP 1 maGhe FROM GheNgoi WHERE maSuatChieu = ?";
                        try (PreparedStatement psCheck = con.prepareStatement(checkSql)) {
                            psCheck.setString(1, maSuat);
                            try (ResultSet rsCheck = psCheck.executeQuery()) {
                                if (rsCheck.next()) hasSeats = true;
                            }
                        } catch (Exception ex) {
                            // nếu table GheNgoi không tồn tại hoặc lỗi, in ra để debug
                            System.err.println("dao_GheNgoi.init: error checking seats for " + maSuat + " -> " + ex.getMessage());
                        }

                        if (!hasSeats) {

                            ArrayList<GheNgoi> seats = createSeatsForSuat(maSuat, DEFAULT_ROWS, DEFAULT_COLS);
                            String insertSql = "INSERT INTO GheNgoi(maGhe, trangThaiGhe, row_idx, col_idx, maSuatChieu) VALUES(?,?,?,?,?)";
                            try (PreparedStatement psIns = con.prepareStatement(insertSql)) {
                                for (GheNgoi g : seats) {
                                    psIns.setString(1, g.getMaGhe());
                                    psIns.setString(2, g.getTrangThai());
                                    psIns.setString(3, g.getRow());
                                    psIns.setString(4, g.getCol());
                                    psIns.setString(5, g.getMaSuatChieu());
                                    try {
                                        psIns.executeUpdate();
                                    } catch (Exception ex2) {
                                        System.err.println("dao_GheNgoi.init: failed insert " + g.getMaGhe() + " -> " + ex2.getMessage());
                                    }
                                }
                            } catch (Exception exIns) {
                                System.err.println("dao_GheNgoi.init: prepare insert failed for maSuat=" + maSuat + " -> " + exIns.getMessage());
                            }
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private ArrayList<GheNgoi> createSeatsForSuat(String maSuatChieu, int rows, int cols) {
        ArrayList<GheNgoi> result = new ArrayList<>();
        String rowName = "ABCDEFGH"; // dùng 8 chữ cái đầu theo yêu cầu
        for (int r = 0; r < rows && r < rowName.length(); r++) {
            String rowLabel = String.valueOf(rowName.charAt(r));
            for (int c = 1; c <= cols; c++) {
                String seatLabel = rowLabel + c; // A1, A2...
                GheNgoi g = new GheNgoi();
                // để tránh PK trùng giữa các suất, prepend maSuatChieu_
                g.setMaGhe(maSuatChieu + "_" + seatLabel);
                g.setTrangThai("TRONG");          // trạng thái ban đầu
                g.setRow(rowLabel);
                g.setCol(String.valueOf(c));
                g.setMaSuatChieu(maSuatChieu);
                result.add(g);
            }
        }
        return result;
    }

    public ArrayList<GheNgoi> getListGheBySuat(String maSuatChieu) {
        ArrayList<GheNgoi> result = new ArrayList<>();
        try {
            ConnectDB.getInstance();
            try (Connection con = ConnectDB.getConnection()) {
                if (con == null) {
                    System.err.println("dao_GheNgoi.getListGheBySuat: Connection null");
                    return result;
                }
                String sql = "SELECT maGhe, trangThaiGhe, row_idx, col_idx FROM GheNgoi WHERE maSuatChieu = ? ORDER BY row_idx, TRY_CAST(col_idx AS INT)";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, maSuatChieu);
                    try (ResultSet rs = ps.executeQuery()) {
                        while (rs.next()) {
                            GheNgoi g = new GheNgoi();
                            g.setMaGhe(rs.getString("maGhe"));
                            g.setTrangThai(rs.getString("trangThaiGhe"));
                            g.setRow(rs.getString("row_idx"));
                            g.setCol(rs.getString("col_idx"));
                            g.setMaSuatChieu(maSuatChieu);
                            // nếu bạn muốn maGhe hiển thị là A1 thay vì maSuat_A1, tách ở GUI
                            result.add(g);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }

    public boolean updateSeatStatus(String maSuatChieu, String seatLabel, String newStatus) {
        String maGhe = maSuatChieu + "_" + seatLabel;
        try {
            ConnectDB.getInstance();
            try (Connection con = ConnectDB.getConnection()) {
                if (con == null) return false;
                String sql = "UPDATE GheNgoi SET trangThaiGhe = ? WHERE maGhe = ?";
                try (PreparedStatement ps = con.prepareStatement(sql)) {
                    ps.setString(1, newStatus);
                    ps.setString(2, maGhe);
                    int n = ps.executeUpdate();
                    return n > 0;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public static String extractSeatLabelFromMaGhe(String maGhe, String maSuatChieu) {
        if (maGhe == null) return null;
        String prefix = maSuatChieu + "_";
        if (maGhe.startsWith(prefix)) return maGhe.substring(prefix.length());
        return maGhe; // nếu không có prefix thì trả nguyên
    }
    
    public static boolean addGheVaoHoaDon(String maHD, String maVe, int gia) {
        String sql = "INSERT INTO ChiTietHoaDon(maHoaDon, maVe, soLuong, thanhTien) VALUES(?,?,?,?)";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, maHD);  
            ps.setString(2, maVe);    
            ps.setInt(3, 1);       
            ps.setDouble(4, gia);    

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public static boolean capNhatTrangThaiGhe(String maSC, String maGhe, String trangThai) {
        String sql = "UPDATE GheNgoi SET trangThai = ? WHERE maSuatChieu=? AND maGhe=?";
        try (Connection con = ConnectDB.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, trangThai);
            ps.setString(2, maSC);
            ps.setString(3, maGhe);
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public String findMaGheByLabel(String maSuatChieu, String label) {
        String sqlExact = "SELECT maGhe FROM GheNgoi WHERE maSuatChieu = ? AND maGhe = ?";
        String sqlUnder = "SELECT maGhe FROM GheNgoi WHERE maSuatChieu = ? AND maGhe = ?";
        String sqlDash  = "SELECT maGhe FROM GheNgoi WHERE maSuatChieu = ? AND maGhe = ?";
        String sqlLike  = "SELECT maGhe FROM GheNgoi WHERE maSuatChieu = ? AND maGhe LIKE ?";
        
        Connection con = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            con = ConnectDB.getConnection();
            if (con == null) return null;

            // 1) Trường hợp maGhe = "A5"
            ps = con.prepareStatement(sqlExact);
            ps.setString(1, maSuatChieu);
            ps.setString(2, label);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getString("maGhe");
            rs.close();
            ps.close();

            // 2) Trường hợp maGhe dạng "SC001_A5"
            ps = con.prepareStatement(sqlUnder);
            ps.setString(1, maSuatChieu);
            ps.setString(2, maSuatChieu + "_" + label);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getString("maGhe");
            rs.close();
            ps.close();

            // 3) Trường hợp maGhe dạng "SC001-A5"
            ps = con.prepareStatement(sqlDash);
            ps.setString(1, maSuatChieu);
            ps.setString(2, maSuatChieu + "-" + label);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getString("maGhe");
            rs.close();
            ps.close();

            // 4) Dạng LIKE (bắt mọi trường hợp có chứa A5)
            ps = con.prepareStatement(sqlLike);
            ps.setString(1, maSuatChieu);
            ps.setString(2, "%" + label);
            rs = ps.executeQuery();
            if (rs.next()) return rs.getString("maGhe");
            rs.close();
            ps.close();

            return null;

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try { if (rs != null) rs.close(); } catch (Exception ex) {}
            try { if (ps != null) ps.close(); } catch (Exception ex) {}
        }

        return null;
    }


}
