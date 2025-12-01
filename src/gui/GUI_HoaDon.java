package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import connectDB.ConnectDB;
import dao.DSKhachHang;
import dao.dao_ChiTietHoaDon;
import dao.dao_HoaDon;
import dao.dao_NhanVien;
import entity.ChiTietHoaDon;
import entity.HoaDon;

public class GUI_HoaDon extends JPanel implements ActionListener{
	public static GUI_HoaDon INSTANCE;
	private JPanel north, center, west,pnlTraCuu;
	private JButton btnTrangChu, btnPhim, btnXuatChieu, btnHoaDon, btnThongKe, btnCaNhan, btnTimKiem , btnXoaTrang, btnInHD,btnHienAll;
	private JLabel lblTitle, lblTD;
	private DefaultTableModel model;
	private JTable table;
	private JScrollPane p;
	private Box BoxTraCuu, BoxTD, Box1, Box2,Box3,BoxXL;
	private JCheckBox chkMaHD,chkNgayLap;
	private JTextField txtMaHD,txtNgayLap;

	public dao_HoaDon dsHoaDon;
	public dao_ChiTietHoaDon dsChiTietHoaDon;
	public dao_NhanVien dsNhanVien;
	public DSKhachHang dsKhachHang;
	
	public ArrayList<HoaDon> listHD;
	public ArrayList<ChiTietHoaDon> listCTHD;
	private JButton btnXemChiTiet;
	private int selectedRow = 0;
	

	public GUI_HoaDon() throws IOException {
		
		ConnectDB.getInstance().connect();
		INSTANCE = this;
		dsChiTietHoaDon = new dao_ChiTietHoaDon();
		dsNhanVien = new dao_NhanVien();
		dsKhachHang = new DSKhachHang();
		dsHoaDon = new dao_HoaDon(dsNhanVien, dsKhachHang);
		
		listHD = dsHoaDon.getList();
		listCTHD = dsChiTietHoaDon.getList();
		setLayout(new BorderLayout());
		setSize(1000, 700);
		// Khởi tạo center panel
		center = new JPanel();
		center.setLayout(new BorderLayout());
		
		//DS hóa đơn
		String[] col = {
			    "Mã hóa đơn","Ngày lập","Số lượng","Mã vé","Giá vé",
			    "Tổng tiền","Mã khách hàng","Mã nhân viên", "Tên phim"
			};
		model = new DefaultTableModel(col, 0);
		table = new JTable(model);
		p = new JScrollPane(table);
		p.setBorder(BorderFactory.createTitledBorder("Danh sách hóa đơn"));
		// Tra cứu
		pnlTraCuu = new JPanel();
		pnlTraCuu.setLayout(new BorderLayout());
		BoxTraCuu = new Box(BoxLayout.Y_AXIS);
		BoxTD = new Box(BoxLayout.X_AXIS);
		BoxTD.add(Box.createHorizontalGlue());
		BoxTD.add(lblTD = new JLabel("Tra cứu"));
		lblTD.setFont(new Font("Arial", Font.BOLD, 21));
		lblTD.setForeground(Color.WHITE);
		BoxTD.add(Box.createHorizontalGlue());
		Box1 = new Box(BoxLayout.Y_AXIS);
		Box1.add(chkMaHD = new JCheckBox("Theo mã hóa đơn"));
		Box1.add(txtMaHD = new JTextField(10));
		txtMaHD.setBorder(BorderFactory.createTitledBorder("Mã hóa đơn"));
		Box2 = new Box(BoxLayout.Y_AXIS);
		Box2.add(chkNgayLap = new JCheckBox("Theo ngày lập"));
		Box2.add(txtNgayLap = new JTextField(10));
		txtNgayLap.setBorder(BorderFactory.createTitledBorder("Ngày lập(dd-MM-yyyy)"));
		Box3 = new Box(BoxLayout.X_AXIS);
		Box3.add(Box.createHorizontalGlue());
		Box3.add(btnTimKiem = new JButton("Tìm kiếm"));
		btnTimKiem.setBackground(Color.BLUE);
		btnTimKiem.addActionListener(this);
		Box3.add(Box.createHorizontalStrut(10));
		Box3.add(btnXoaTrang= new JButton("Xóa trắng"));
		btnXoaTrang.setBackground(Color.RED);
		btnXoaTrang.addActionListener(this);
		Box3.add(Box.createHorizontalGlue());
		
		BoxTraCuu.add(BoxTD);
		BoxTraCuu.add(Box1.createVerticalStrut(10));
		BoxTraCuu.add(Box1);
		BoxTraCuu.add(Box1.createVerticalStrut(10));
		BoxTraCuu.add(Box2);
		BoxTraCuu.add(Box1.createVerticalStrut(10));
		BoxTraCuu.add(Box3);
		pnlTraCuu.add(BoxTraCuu, BorderLayout.NORTH);
		
		//Xử lí hóa đơn
		BoxXL = new Box(BoxLayout.X_AXIS);
		BoxXL.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0)); 
		BoxXL.add(Box.createGlue());
		BoxXL.add(btnInHD = new JButton("In hóa đơn"));
		btnInHD.setBackground(Color.BLUE);
		BoxXL.add(Box.createHorizontalStrut(10));
		btnInHD.addActionListener(this);
		
		//Nút xem chi tiết
		BoxXL.add(btnXemChiTiet = new JButton("Xem chi tiết:"));
		btnXemChiTiet.setBackground(Color.BLUE);
		btnXemChiTiet.addActionListener(this);
		BoxXL.add(Box.createHorizontalStrut(10));
		BoxXL.add(btnHienAll = new JButton("Hiện tất cả"));
		btnHienAll.setBackground(Color.BLUE);
		BoxXL.add(Box.createGlue());
		btnHienAll.addActionListener(this);
		
		
		realoadHoaDon(listHD, dsChiTietHoaDon,model);
		center.add(p, BorderLayout.CENTER);
		center.add(pnlTraCuu, BorderLayout.EAST);
		center.add(BoxXL, BorderLayout.SOUTH);
		
		add(center, BorderLayout.CENTER);
	}
	// Method để style button
	private void styleButton(JButton button) {
	    button.setMaximumSize(new Dimension(150, 40)); // Giới hạn chiều rộng
	    button.setAlignmentX(Component.CENTER_ALIGNMENT); // Căn giữa
	    button.setBackground(new Color(19, 15, 55));
	    button.setForeground(Color.WHITE);
	    button.setBorderPainted(false);
	    button.setFocusPainted(false);
	}

	public static void main(String[] args) {
		try {
			new GUI_HoaDon();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static void realoadHoaDon(ArrayList<HoaDon> HD, dao_ChiTietHoaDon dsCT, DefaultTableModel model) {
	    // xóa toàn bộ rows cũ trước khi load
	    model.setRowCount(0);

	    if (HD == null || HD.isEmpty()) return;

	    for (HoaDon i : HD) {
	        ArrayList<ChiTietHoaDon> l = dsCT.getCTHoaDon(i.getMaHoaDon());
	        if (l == null) l = new ArrayList<>();

	        String maHD = i.getMaHoaDon();
	        LocalDateTime ngayLap = i.getNgayLap();

	        int soLuong = l.size();

	        // nối danh sách mã vé (an toàn)
	        StringBuilder sbMaVe = new StringBuilder();
	        for (ChiTietHoaDon j : l) {
	            if (j != null && j.getMaVe() != null) {
	                if (sbMaVe.length() > 0) sbMaVe.append(" | ");
	                sbMaVe.append(j.getMaVe());
	            }
	        }
	        String maVe = sbMaVe.toString();

	        float gia = 0f;
	        if (!l.isEmpty()) {
	            gia = l.get(0).getThanhTien();
	        }


	        int tongTien;
	        try {

	            tongTien = i.getTongTien();
	        } catch (Exception ex) {
	            // fallback
	            tongTien = soLuong * (int) gia;
	        }

	        String maKH = (i.getKhachHang() != null) ? i.getKhachHang().getMaKH() : "";
	        String maNV = (i.getNhanVien() != null) ? i.getNhanVien().getMaNV() : "";

	        model.addRow(new Object[] {
	        	    maHD,
	        	    ngayLap,
	        	    soLuong,
	        	    maVe,
	        	    gia,
	        	    tongTien,
	        	    maKH,
	        	    maNV,
	        	    getTenPhimByMaHD(maHD)  // <-- thêm dòng này
	        	});
	    }
	}
	
	private static String getTenPhimByMaHD(String maHD) {
	    String ten = "";
	    String sql =
	        "SELECT DISTINCT p.tenPhim " +
	        "FROM ChiTietHoaDon c " +
	        "JOIN VePhim v ON c.maVe = v.maVe " +
	        "JOIN SuatChieu s ON v.maSuatChieu = s.maSuatChieu " +
	        "JOIN Phim p ON s.maPhim = p.maPhim " +
	        "WHERE c.maHoaDon = ?";

	    try (Connection con = ConnectDB.getConnection();
	         PreparedStatement ps = con.prepareStatement(sql)) {

	        ps.setString(1, maHD);
	        ResultSet rs = ps.executeQuery();
	        while (rs.next()) {
	            if (!ten.isEmpty()) ten += " | ";
	            ten += rs.getString(1);
	        }
	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	    return ten;
	}

	
	public void refreshData() {
	    // chạy truy vấn DB trên thread nền, cập nhật table trên EDT
	    new Thread(() -> {
	        ArrayList<HoaDon> newList;
	        try {
	            newList = dsHoaDon.getList(); 
	        } catch (Exception e) {
	            e.printStackTrace();
	            return;
	        }
	        SwingUtilities.invokeLater(() -> {
	            try {
	                realoadHoaDon(newList, this.dsChiTietHoaDon, this.model);
	            } catch (Exception ex) {
	                ex.printStackTrace();
	            }
	        });
	    }).start();
	}

	public void setHoaDonData(ArrayList<HoaDon> hdList, dao.dao_ChiTietHoaDon dsCT) {
	    if (hdList == null) hdList = new ArrayList<>();
	    final ArrayList<HoaDon> copy = new ArrayList<>(hdList); 
	    final dao.dao_ChiTietHoaDon ctDao = dsCT == null ? new dao.dao_ChiTietHoaDon() : dsCT;

	    // cập nhật GUI
	    SwingUtilities.invokeLater(() -> {
	        try {
	            realoadHoaDon(copy, ctDao, this.model);
	        } catch (Exception ex) {
	            ex.printStackTrace();
	        }
	    });
	}

	public static void requestReload() {
	    if (INSTANCE == null) {
	        System.out.println("DEBUG: GUI_HoaDon.INSTANCE is null");
	        return;
	    }
	    INSTANCE.refreshData();
	}
	
	private ArrayList<HoaDon> filterHoaDon(ArrayList<HoaDon> source, String ma, String ngayStr) throws DateTimeParseException {
	    ArrayList<HoaDon> res = new ArrayList<>();
	    if (source == null || source.isEmpty()) return res;

	    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd-MM-yyyy");
	    LocalDate ngayFilter = null;
	    if (ngayStr != null) {
	        ngayFilter = LocalDate.parse(ngayStr, fmt);
	    }

	    for (HoaDon hd : source) {
	        if (hd == null) continue;

	        boolean okMa = true;
	        boolean okNgay = true;

	        if (ma != null) {
	            String maHd = hd.getMaHoaDon() == null ? "" : hd.getMaHoaDon();
	            okMa = maHd.toLowerCase().contains(ma.toLowerCase());
	        }

	        if (ngayFilter != null) {
	            LocalDateTime ngayLap = hd.getNgayLap();
	            if (ngayLap == null) {
	                okNgay = false;
	            } else {
	                okNgay = ngayLap.toLocalDate().equals(ngayFilter);
	            }
	        }

	        if (okMa && okNgay) res.add(hd);
	    }

	    return res;
	}

	
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		if(e.getSource() == btnXoaTrang) {
			XoaTrang();
		}
		if(e.getSource() == btnXemChiTiet) {
			selectedRow = table.getSelectedRow();
			if(selectedRow == 0) {
				JOptionPane.showMessageDialog(this, "Vui lòng chọn hóa đơn cần xem!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            return;
			}
			String ma = String.valueOf(table.getValueAt(selectedRow, 0));
			new GUI_ChiTietHoaDon(ma);
		}
		if(e.getSource() == btnInHD) {
			selectedRow = table.getSelectedRow();
			if(selectedRow != 0)
				JOptionPane.showMessageDialog(this, "In hóa đơn thành công!");
		}
		if (e.getSource() == btnTimKiem) {
	        // Lấy điều kiện
	        boolean byMa = chkMaHD.isSelected();
	        boolean byNgay = chkNgayLap.isSelected();

	        //Kiểm tra dữ liệu
	        if (!byMa && !byNgay) {
	            JOptionPane.showMessageDialog(this, "Vui lòng chọn tiêu chí tìm kiếm (mã hóa đơn và/hoặc ngày lập).", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	            return;
	        }

	        String maInput = txtMaHD.getText().trim();
	        String ngayInput = txtNgayLap.getText().trim();

	        if (byMa && maInput.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Vui lòng nhập Mã hóa đơn để tìm.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	            return;
	        }

	        if (byNgay && ngayInput.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Vui lòng nhập Ngày lập (dd-MM-yyyy) để tìm.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	            return;
	        }

	        // Lọc danh sách
	        ArrayList<HoaDon> all = dsHoaDon.getList();
	        ArrayList<HoaDon> filtered;
	        try {
	            filtered = filterHoaDon(all, byMa ? maInput : null, byNgay ? ngayInput : null);
	        } catch (DateTimeParseException ex) {
	            JOptionPane.showMessageDialog(this, "Định dạng ngày không hợp lệ. Vui lòng dùng dd-MM-yyyy.", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        this.setHoaDonData(filtered, this.dsChiTietHoaDon);

	        return;
	    }

	    if (e.getSource() == btnHienAll) {
	        ArrayList<HoaDon> all = dsHoaDon.getList();
	        this.setHoaDonData(all, this.dsChiTietHoaDon);
	        XoaTrang();
	        return;
	    }
	}
	private void XoaTrang() {
		chkMaHD.setSelected(false);
		txtMaHD.setText("");
		chkNgayLap.setSelected(false);
		txtNgayLap.setText("");
	}
}