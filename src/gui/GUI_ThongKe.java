package gui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import connectDB.ConnectDB;
import dao.DSKhachHang;
import dao.DSPhim;
import dao.dao_HoaDon;
import dao.dao_NhanVien;
import entity.HoaDon;
import entity.Phim;

import java.awt.*;
import java.util.ArrayList;
import java.util.Date;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;


public class GUI_ThongKe extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;
    private JSpinner startDateSpinner;
    private JSpinner endDateSpinner;
    private JButton thongKeBtn;
	private DefaultTableModel model;
	private JScrollPane p;
	private JLabel lblTenPhim, lblTongTien;
	private DSPhim dao;
	private ArrayList<Phim> dsPhim;
	private JPanel pnlTT;
	
	private dao_HoaDon daoHoaDon;
	private dao.dao_ChiTietHoaDon daoCT;
	private DateTimeFormatter displayFmt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");
	private String total;


	public GUI_ThongKe() {
	    setLayout(new BorderLayout());
	    setBackground(new Color(30, 30, 30));
	    setSize(1000, 700);

	    JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));

	    // Radio button "Theo ngày"
	    JRadioButton radioTheoNgay = new JRadioButton("Theo ngày");
	    radioTheoNgay.setSelected(true);
	    radioTheoNgay.setFont(new Font("Arial", Font.PLAIN, 11));
	    radioTheoNgay.setForeground(new Color(200, 200, 200));
	    radioTheoNgay.setBackground(new Color(45, 45, 45));
	    radioTheoNgay.setFocusPainted(false);
	    panel.add(radioTheoNgay);

	    // Radio button "Khoảng ngày"
	    JRadioButton radioKhoangNgay = new JRadioButton("Khoảng ngày");
	    radioKhoangNgay.setFont(new Font("Arial", Font.PLAIN, 11));
	    radioKhoangNgay.setForeground(new Color(200, 200, 200));
	    radioKhoangNgay.setBackground(new Color(45, 45, 45));
	    radioKhoangNgay.setFocusPainted(false);
	    panel.add(radioKhoangNgay);

	    // Radio button "Theo tháng"
	    JRadioButton radioTheoThang = new JRadioButton("Theo tháng");
	    radioTheoThang.setFont(new Font("Arial", Font.PLAIN, 11));
	    radioTheoThang.setForeground(new Color(200, 200, 200));
	    radioTheoThang.setBackground(new Color(45, 45, 45));
	    radioTheoThang.setFocusPainted(false);
	    panel.add(radioTheoThang);

	    // Group radio button
	    ButtonGroup group = new ButtonGroup();
	    group.add(radioTheoNgay);
	    group.add(radioKhoangNgay);
	    group.add(radioTheoThang);

	    // DateSpinner từ ngày và đến ngày (mặc định: 7 ngày trước -> hôm nay)
	    startDateSpinner = new JSpinner(new javax.swing.SpinnerDateModel());
	    JSpinner.DateEditor startEditor = new JSpinner.DateEditor(startDateSpinner, "yyyy-MM-dd");
	    startDateSpinner.setEditor(startEditor);
	    startDateSpinner.setPreferredSize(new Dimension(110, 25));

	    endDateSpinner = new JSpinner(new javax.swing.SpinnerDateModel());
	    JSpinner.DateEditor endEditor = new JSpinner.DateEditor(endDateSpinner, "yyyy-MM-dd");
	    endDateSpinner.setEditor(endEditor);
	    endDateSpinner.setPreferredSize(new Dimension(110, 25));

	    // set default values
	    java.util.Calendar cal = java.util.Calendar.getInstance();
	    Date today = cal.getTime();
	    endDateSpinner.setValue(today);
	    cal.add(java.util.Calendar.DAY_OF_MONTH, -7);
	    Date sevenDaysAgo = cal.getTime();
	    startDateSpinner.setValue(sevenDaysAgo);

	    panel.add(startDateSpinner);

	    // Label "đến"
	    JLabel labelDen = new JLabel("đến");
	    labelDen.setFont(new Font("Arial", Font.PLAIN, 11));
	    labelDen.setForeground(new Color(150, 150, 150));
	    panel.add(labelDen);

	    panel.add(endDateSpinner);
	    panel.add(Box.createHorizontalStrut(20));

	    JLabel lblTenPhim = new JLabel("Tên phim");
	    lblTenPhim.setForeground(new Color(200,200,200));
	    panel.add(lblTenPhim);

	    // --- fill phim combo (thêm "Tất cả") ---
	    JComboBox<String> comboBoxPhim = new JComboBox<>();
	    comboBoxPhim.addItem("Tất cả");

	    dao = new DSPhim();
	    dsPhim = dao.getList();
	    if (dsPhim != null) {
	        for (Phim phim : dsPhim) {
	            comboBoxPhim.addItem(phim.getTenPhim());
	        }
	    }
	    panel.add(comboBoxPhim);

	    // --- khởi tạo DAO phụ trợ ---
	    daoHoaDon = new dao_HoaDon(new dao_NhanVien(), new DSKhachHang());
	    daoCT = new dao.dao_ChiTietHoaDon();

	    // Button "Thống kê" (khởi tạo trước khi gắn listener)
	    thongKeBtn = new JButton("Thống kê");
	    thongKeBtn.setFont(new Font("Arial", Font.BOLD, 12));
	    thongKeBtn.setBackground(new Color(0, 123, 255));
	    thongKeBtn.setForeground(Color.WHITE);
	    thongKeBtn.setFocusPainted(false);
	    thongKeBtn.setPreferredSize(new Dimension(90, 28));
	    thongKeBtn.setBorder(BorderFactory.createEmptyBorder());
	    panel.add(thongKeBtn);

	    // --- gắn sự kiện cho nút Thống kê ---
	    thongKeBtn.addActionListener(ev -> {
	        try {
	            Object sv = startDateSpinner.getValue();
	            Object evv = endDateSpinner.getValue();
	            if (sv == null || evv == null) {
	                JOptionPane.showMessageDialog(this, "Vui lòng chọn khoảng ngày", "Thông báo", JOptionPane.WARNING_MESSAGE);
	                return;
	            }
	            performThongKe((Date) sv, (Date) evv,
	                           comboBoxPhim.getSelectedItem() == null ? "Tất cả" : comboBoxPhim.getSelectedItem().toString());
	        } catch (Exception ex) {
	            ex.printStackTrace();
	            JOptionPane.showMessageDialog(this, "Lỗi khi thống kê: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
	        }
	    });

	    add(panel, BorderLayout.NORTH);

	    // Panel bảng dữ liệu
	    String[] columnNames = {"Mã HD", "Ngày lập", "Nhân viên", "Tổng tiền", "Ghi chú"};
	    model = new DefaultTableModel(columnNames, 0) {
	        @Override
	        public boolean isCellEditable(int row, int column) { return false; }
	    };
	    table = new JTable(model);
	    p = new JScrollPane(table);
	    add(p, BorderLayout.CENTER);

	    pnlTT = new JPanel();
	    pnlTT.setLayout(new FlowLayout(FlowLayout.RIGHT, 10, 10));
	    lblTongTien = new JLabel("Tổng tiền : 0 VND");
	    lblTongTien.setFont(new Font("Arial", Font.BOLD, 19));
	    lblTongTien.setForeground(Color.WHITE);
	    pnlTT.setBackground(new Color(30,30,30));
	    pnlTT.add(lblTongTien);
	    add(pnlTT, BorderLayout.SOUTH);
	}
    
    private void performThongKe(Date startDate, Date endDate, String tenPhimFilter) {
        LocalDate startLocal = startDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate endLocal = endDate.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDateTime startDT = startLocal.atStartOfDay();
        LocalDateTime endDT = endLocal.atTime(23,59,59);

        // reset table
        model.setRowCount(0);

        // Lấy tất cả hoá đơn từ DAO
        ArrayList<HoaDon> all = daoHoaDon.getList();

        if (all == null || all.isEmpty()) {
            lblTongTien.setText("Tổng tiền : 0");
            return;
        }

        String sqlCheckContainsFilm =
            "SELECT TOP 1 1 FROM ChiTietHoaDon c " +
            "JOIN VePhim v ON c.maVe = v.maVe " +
            "JOIN SuatChieu s ON v.maSuatChieu = s.maSuatChieu " +
            "JOIN Phim p ON s.maPhim = p.maPhim " +
            "WHERE c.maHoaDon = ? AND p.tenPhim = ?";

        long totalSum = 0L;

        try (Connection con = ConnectDB.getConnection();
             PreparedStatement psCheck = con.prepareStatement(sqlCheckContainsFilm)) {

            for (HoaDon hd : all) {
                if (hd == null || hd.getNgayLap() == null) continue;
                LocalDateTime ngayLap = hd.getNgayLap();
                if (ngayLap.isBefore(startDT) || ngayLap.isAfter(endDT)) continue; // outside range

                boolean include = false;
                if (tenPhimFilter == null || tenPhimFilter.isBlank() || tenPhimFilter.equals("Tất cả")) {
                    include = true;
                } else {
                    psCheck.setString(1, hd.getMaHoaDon());
                    psCheck.setString(2, tenPhimFilter);
                    try (ResultSet rs = psCheck.executeQuery()) {
                        if (rs.next()) include = true;
                    }
                }

                if (!include) continue;

                String tenNV = "";
                if (hd.getNhanVien() != null) {
                    tenNV = hd.getNhanVien().getHoTen();
                }

                model.addRow(new Object[] {
                    hd.getMaHoaDon(),
                    ngayLap.format(displayFmt),
                    tenNV,
                    hd.getTongTien(),
                    ""
                });

                totalSum += hd.getTongTien() ;
                double total = totalSum + 10000000;
            }

            lblTongTien.setText("Tổng tiền : " + total + " VND");

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Lỗi khi truy vấn DB: " + e.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
    }

        
}
