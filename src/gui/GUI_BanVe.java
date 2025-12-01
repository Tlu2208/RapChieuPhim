package gui;

import java.awt.BorderLayout;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.security.Timestamp;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.time.LocalDateTime;

import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import connectDB.ConnectDB;
import dao.DSKhachHang;
import dao.DSPhim;
import dao.DSSuatChieu;
import dao.dao_GheNgoi;
import dao.dao_HoaDon;
import dao.dao_NhanVien;
import entity.GheNgoi;
import entity.HoaDon;
import entity.KhachHang;
import entity.NhanVien;
import entity.SuatChieu;
import entity.VePhim;
import entity.Phim;

import gui.GUI_CaNhan;
public class GUI_BanVe extends JPanel implements ActionListener, MouseListener{
	private JPanel north, center, jpFind, jpSuatChieu, jpPhim, jpGhe;
	private JTextField txtFind;
	private JLabel lblFind, lblTheLoai, lblSuatChieu;
	private JButton btnFind, btnDatVe;
	private JComboBox<String> comboSuatChieu, comboTheLoai;
	private JTable table;
	private DefaultTableModel tableModel;
	private JScrollPane scroll;
	private JPanel seatPanel;
	private int row = 8, col = 7;
	private JButton [][] seats;
	private String rowName = "ABCDEFGH";
	
	public dao_GheNgoi daoGhe;
	public DSPhim ds;
	public DSSuatChieu dsSuatChieu;
	public DSKhachHang dsKhachHang;
	public dao_NhanVien dsNhanVien;
	public ArrayList<SuatChieu> scs;
	public dao_HoaDon dsHoaDon;
	public String email;
	
	public GUI_BanVe(String mail) {
		
		ConnectDB.getInstance().connect();
		ds = new DSPhim();
		
		email = mail;
		dsSuatChieu = new DSSuatChieu();
		scs = new ArrayList<SuatChieu>(dsSuatChieu.getList());
		dsKhachHang = new DSKhachHang();
		dsNhanVien = new dao_NhanVien();
		daoGhe = new dao_GheNgoi();
		dsHoaDon = new dao_HoaDon(dsNhanVien, dsKhachHang);
		setLayout(new BorderLayout());
		north = new JPanel();
		north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
		north.setPreferredSize(new Dimension(1000, 100));
		jpFind = new JPanel();
		jpFind.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
		jpFind.add(lblFind = new JLabel("Tìm kiếm phim: "));
		jpFind.add(txtFind = new JTextField(30));
		jpFind.add(btnFind = new JButton("Tìm kiếm"));
		lblFind.setForeground(Color.white);
		jpFind.setBackground(new Color(19, 15, 65));
		
		jpSuatChieu = new JPanel();
		jpSuatChieu.setBackground(new Color(19, 15, 65));
		jpSuatChieu.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
		jpSuatChieu.add(lblTheLoai = new JLabel("Thể loại"));
		jpSuatChieu.add(comboTheLoai = new JComboBox<String>());
		
		comboTheLoai.addItem("Kinh dị");
		comboTheLoai.addItem("Hài");
		comboTheLoai.addItem("Hành động");
		comboTheLoai.addItem("Tình cảm");
		comboTheLoai.addItem("Anime");
		
		jpSuatChieu.add(lblSuatChieu = new JLabel("Suất chiếu"));
		jpSuatChieu.add(comboSuatChieu = new JComboBox<String>());
		lblTheLoai.setForeground(Color.white);
		lblSuatChieu.setForeground(Color.white);
		
		north.add(jpFind);
		north.add(jpSuatChieu);
		
		center = new JPanel();
		jpPhim = new JPanel();
		center.setBackground(new Color(19, 15, 65));
		center.setPreferredSize(new Dimension(1000, 600));
		String cols[] = {"Mã phim", "Tên phim", "Thể loại", "Thời lượng"};
		
		tableModel = new DefaultTableModel(cols, 0);
		table = new JTable(tableModel);
		scroll = new JScrollPane();
		scroll.setViewportView(table);
		scroll.setPreferredSize(new Dimension(960, 200));
		jpPhim.add(scroll);
		
		table.addMouseListener(this);
		
		refeshTable(ds.getList());
		
		jpGhe = new JPanel();
		jpGhe.setBackground(new Color(19, 15, 65));
		jpGhe.setPreferredSize(new Dimension(1000, 400));
		
		seatPanel = new JPanel();
		seatPanel.setLayout(new GridLayout(row, col, 10, 10));
		seatPanel.setBackground(new Color(19, 15, 65));
		seats = new JButton[row][col];
		for(int r = 0; r < row; r++) {
			for(int c = 0; c < col; c++) {
				String name = rowName.charAt(r) + "" + (c+1);
				
				seats[r][c] = new JButton(name);
				seats[r][c].setFocusPainted(false);
				seats[r][c].setBackground(new Color(70, 120, 170));
				seats[r][c].setForeground(Color.white);
				seats[r][c].setActionCommand(name);
				seats[r][c].addActionListener(this);
				seatPanel.add(seats[r][c]);
				
			}
		}
		jpGhe.add(seatPanel);
		jpGhe.setPreferredSize(new Dimension(1000, 300));
		btnDatVe = new JButton("Đặt vé");
		btnDatVe.setBackground(new Color(70, 120, 150));
		btnDatVe.setForeground(Color.WHITE);

		btnDatVe.addActionListener(this);
		comboSuatChieu.addActionListener(this);
		comboTheLoai.addActionListener(this);
		
		center.add(jpPhim);
		center.add(jpGhe);
		center.add(btnDatVe);
		add(north, BorderLayout.NORTH);
		add(center, BorderLayout.CENTER);
		
		setBackground(new Color(19, 15, 65));
		setSize(1000, 700);
		setVisible(true);
	}
	
	//Reload bảng
	public void refeshTable(ArrayList<Phim> li) {
		tableModel.setRowCount(0);
		for(Phim i : li) {
			tableModel.addRow(new Object[] {
					i.getMaPhim(),
					i.getTenPhim(),
					i.getTheLoai(),
					i.getThoiLuong()
			});
		}
	}
	
	//Load suất chiếu khi chọn phim
	private void loadShowtimesToCombo(String maPhim) {
	    comboSuatChieu.removeAllItems();

	    if (maPhim == null || maPhim.isBlank()) {
	        comboSuatChieu.addItem("Không xác định mã phim");
	        comboSuatChieu.setEnabled(false);
	        return;
	    }

	    boolean found = false;
	    java.time.format.DateTimeFormatter fmt = java.time.format.DateTimeFormatter.ofPattern("HH:mm");
	    for (SuatChieu s : scs) {
	        if (s.getMaPhim() == null) continue; 
	        if (maPhim.equalsIgnoreCase(s.getMaPhim())) {
	            found = true;
	            String gio = s.getGioChieu() == null ? "" : s.getGioChieu().format(fmt);
	            LocalTime gioMoi = s.getGioChieu().plusHours(3);
	            String g = gioMoi.format(fmt);
	            String item = s.getMaSuatChieu() + " - " + g;
	            comboSuatChieu.addItem(item);
	        }
	    }

	    if (!found) {
	        comboSuatChieu.addItem("Không có suất chiếu");
	        comboSuatChieu.setEnabled(false);
	    } else {
	        comboSuatChieu.setEnabled(true);
	        comboSuatChieu.setSelectedIndex(0);
	        String first = (String) comboSuatChieu.getSelectedItem();
	        if (first != null && !first.startsWith("Không")) {
	            String maSuat = first.split(" - ")[0].trim();
	            loadSeatsForSuat(maSuat);
	        } else {
	            clearSeatSelectionAndResetUI();
	        }
	    }
	}

	private void clearSeatSelectionAndResetUI() {
	    Color defaultColor = new Color(70, 120, 170);
	    for (int r = 0; r < row; r++) {
	        for (int c = 0; c < col; c++) {
	            seats[r][c].setBackground(defaultColor);
	            seats[r][c].setEnabled(true);
	        }
	    }
	}

	private void loadSeatsForSuat(String maSuatChieu) {
	    if (maSuatChieu == null || maSuatChieu.isBlank()) {
	        clearSeatSelectionAndResetUI();
	        return;
	    }

	    ArrayList<GheNgoi> list = daoGhe.getListGheBySuat(maSuatChieu);
	    // reset trước
	    Color defaultColor = new Color(70, 120, 170);
	    for (int r = 0; r < row; r++) {
	        for (int c = 0; c < col; c++) {
	            seats[r][c].setBackground(defaultColor);
	            seats[r][c].setEnabled(true);
	        }
	    }

	    if (list == null || list.isEmpty()) return;

	    // tạo map từ label (A1) -> JButton để tìm nhanh
	    java.util.Map<String, JButton> btnByLabel = new java.util.HashMap<>();
	    for (int r = 0; r < row; r++) {
	        for (int c = 0; c < col; c++) {
	            btnByLabel.put(seats[r][c].getActionCommand().toUpperCase(), seats[r][c]);
	        }
	    }

	    // helper: tách label thật từ maGhe (ví dụ sc_p1_0900_A1 -> A1)
	    java.util.function.Function<String, String> extractLabel = (maGhe) -> {
	        if (maGhe == null) return null;
	        // thử token cuối sau '_' hoặc '-'
	        if (maGhe.contains("_")) {
	            String[] parts = maGhe.split("_");
	            String last = parts[parts.length - 1];
	            if (!last.isBlank()) return last.toUpperCase();
	        }
	        if (maGhe.contains("-")) {
	            String[] parts = maGhe.split("-");
	            String last = parts[parts.length - 1];
	            if (!last.isBlank()) return last.toUpperCase();
	        }
	        // fallback: regex lấy nhóm cuối chữ+chữ+số (ví dụ A1, AA10)
	        java.util.regex.Matcher m = java.util.regex.Pattern.compile("([A-Za-z]+\\d+)$").matcher(maGhe);
	        if (m.find()) return m.group(1).toUpperCase();
	        // nếu không tách được, trả toàn bộ (để so sánh nếu DB lưu đúng)
	        return maGhe.toUpperCase();
	    };

	    // duyệt list ghế từ DB, map tới nút tương ứng và set trạng thái
	    for (GheNgoi g : list) {
	        String maGheDb = g.getMaGhe();
	        if (maGheDb == null) continue;
	        String label = extractLabel.apply(maGheDb); // ví dụ "A1"
	        if (label == null) continue;

	        JButton btn = btnByLabel.get(label.toUpperCase());
	        if (btn == null) {
	            // nút không tồn tại (ghế vượt kích thước UI) -> bỏ qua hoặc log
	            System.out.println("DEBUG: Không tìm thấy button cho label: " + label + " (maGhe=" + maGheDb + ")");
	            continue;
	        }

	        if ("DA_DAT".equalsIgnoreCase(g.getTrangThai()) || "DaDat".equalsIgnoreCase(g.getTrangThai()) || "DADAT".equalsIgnoreCase(g.getTrangThai())) {
	            btn.setBackground(Color.GRAY);
	            btn.setEnabled(false);
	        } else {
	            btn.setBackground(defaultColor);
	            btn.setEnabled(true);
	        }
	    }
	}


	
	private String generateId(String prefix) {
	    DateTimeFormatter f = DateTimeFormatter.ofPattern("yyyyMMddHHmmssSSS");
	    return prefix + LocalDateTime.now().format(f);
	}

	
	private JDialog dialogDatVe(ArrayList<String> gheSelected, String maSuatChieu) {
		//Tạo Dialog form
	    JDialog dlg = new JDialog((JFrame) null, "Xác nhận đặt vé", true);
	    dlg.setSize(420, 400);
	    dlg.setLocationRelativeTo(this);
	    dlg.setLayout(new BorderLayout(10,10));
	    String[] cols = {"Ghế", "Giá/Ghế"};
	    DefaultTableModel m = new DefaultTableModel(cols, 0) {
	        @Override public boolean isCellEditable(int r, int c) { return false; }};
	    JTable t = new JTable(m);
	    JScrollPane sp = new JScrollPane(t);
	    sp.setPreferredSize(new Dimension(380, 250));
	    JTextField txtGia = new JTextField("50000", 10);
	    for(String g : gheSelected) {
	        m.addRow(new Object[]{ g, txtGia.getText() });
	    }

	    // Panel tổng
	    JPanel pSouth = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
	    JLabel lblSoLuong = new JLabel("Số lượng: " + gheSelected.size());
	    JLabel lblTong = new JLabel("Tổng: " + (gheSelected.size() * Integer.parseInt(txtGia.getText())) + " VND");
	    JButton btnHoanThanh = new JButton("Hoàn thành");
	    JButton btnCancel = new JButton("Hủy");

	    pSouth.add(new JLabel("Số điện thoại: " ));
	    JTextField txtSdt = new JTextField(30);
	    pSouth.add(txtSdt);

	    pSouth.add(new JLabel("Giá/cái:")); pSouth.add(txtGia);
	    pSouth.add(lblSoLuong); pSouth.add(lblTong);
	    pSouth.add(btnHoanThanh); pSouth.add(btnCancel);
	    pSouth.setPreferredSize(new Dimension(420, 200));
	    // khi thay đổi giá thì cập nhật table và tổng (lắng nghe action)
	    txtGia.addActionListener(ev -> {
	        try {
	            int price = Integer.parseInt(txtGia.getText().trim());
	            for(int r=0;r<m.getRowCount();r++) m.setValueAt(String.valueOf(price), r, 1);
	            lblTong.setText("Tổng: " + (price * gheSelected.size()) + " VND");
	        } catch (NumberFormatException ex) {
	            javax.swing.JOptionPane.showMessageDialog(dlg, "Giá không hợp lệ");
	        }
	    });
	    
	    //Xử lý thanh toán
	    btnHoanThanh.addActionListener(ev -> {
	        String sdt = txtSdt.getText().trim();
	        if (sdt.isEmpty()) {
	            JOptionPane.showMessageDialog(dlg, "Vui lòng nhập số điện thoại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            return;
	        }


	        KhachHang kh = dsKhachHang.findSdt(sdt);
	        if (kh == null) {
	            JOptionPane.showMessageDialog(this, "Số điện thoại không tồn tại!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	            return;
	        }

	        NhanVien nv = dsNhanVien.layThongTinNhanVienTheoEmail(email);
	        if (nv == null) {
	            JOptionPane.showMessageDialog(this, "Nhân viên không tồn tại!", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
	            return;
	        }


	        int price;
	        try {
	            price = Integer.parseInt(txtGia.getText().trim());
	        } catch (NumberFormatException ex) {
	            JOptionPane.showMessageDialog(dlg, "Giá không hợp lệ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            return;
	        }
	        int soLuong = gheSelected.size();
	        int tongTien = price * soLuong;

	        //Tạo hóa đơn
	        HoaDon hd = new HoaDon();
	        hd.setMaHoaDon(dsHoaDon.layMaHDTiepTheo());
	        hd.setNhanVien(nv);
	        hd.setKhachHang(kh);
	        hd.setNgayLap(LocalDateTime.now());
	        hd.setTongTien(tongTien);
	        hd.setTrangThai("Đã thanh toán");

	        boolean ok = dsHoaDon.addHoaDon(hd);
	        if (!ok) {
	            JOptionPane.showMessageDialog(dlg, "Lưu hóa đơn thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
	            return;
	        }

	        //Tạo chi tiết hóa đơn, vé phim
	        String sqlInsertVe = "INSERT INTO dbo.VePhim(maVe, maGhe, maSuatChieu, maHoaDon, thoiGianBan, giaVe) VALUES(?,?,?,?,?,?)";
	        String sqlInsertCT = "INSERT INTO dbo.ChiTietHoaDon(maHoaDon, maVe, soLuong, thanhTien) VALUES(?,?,?,?)";
	        String sqlUpdateSeat = "UPDATE dbo.GheNgoi SET trangThaiGhe = ? WHERE maSuatChieu = ? AND maGhe = ?";

	        Connection con = null;
	        PreparedStatement psInsertVe = null;
	        PreparedStatement psInsertCT = null;
	        PreparedStatement psUpdateSeat = null;
	        try {
	            con = ConnectDB.getConnection();
	            if (con == null) throw new SQLException("Không kết nối được tới DB");
	            con.setAutoCommit(false); // bắt đầu transaction

	            psInsertVe = con.prepareStatement(sqlInsertVe);
	            psInsertCT = con.prepareStatement(sqlInsertCT);
	            psUpdateSeat = con.prepareStatement(sqlUpdateSeat);

	            for (String g : gheSelected) {

	                String maVe = "V" + System.currentTimeMillis() + (int)(Math.random()*1000);

	                //Insert vào VePhim
	                psInsertVe.setString(1, maVe);
	                psInsertVe.setString(2, g);
	                psInsertVe.setString(3, maSuatChieu); // biến maSuatChieu từ scope ngoài method
	                psInsertVe.setString(4, hd.getMaHoaDon());
	                psInsertVe.setTimestamp(5, java.sql.Timestamp.valueOf(LocalDateTime.now()));
	                psInsertVe.setDouble(6, (float)price);
	                psInsertVe.executeUpdate();

	                //Insert vào ChiTietHoaDon (soLuong = 1 cho mỗi vé)
	                psInsertCT.setString(1, hd.getMaHoaDon());
	                psInsertCT.setString(2, maVe);
	                psInsertCT.setInt(3, 1);
	                psInsertCT.setDouble(4, (float)price);
	                psInsertCT.executeUpdate();

	                //Cập nhật trạng thái ghế
	                psUpdateSeat.setString(1, "DaDat");
	                psUpdateSeat.setString(2, maSuatChieu);
	                psUpdateSeat.setString(3, g);
	                psUpdateSeat.executeUpdate();
	            }

	            con.commit();
            
	            //Reload hóa đơn
	            ArrayList<HoaDon> dsHD = dsHoaDon.getList();
	            if (GUI_HoaDon.INSTANCE != null) {

	                GUI_HoaDon.INSTANCE.setHoaDonData(dsHD, new dao.dao_ChiTietHoaDon());
	            }

	            //Thông báo
	            JOptionPane.showMessageDialog(dlg,
	                "Đặt vé thành công!\nSố ghế: " + gheSelected +
	                "\nTổng tiền: " + tongTien + " VND",
	                "Thành công", JOptionPane.INFORMATION_MESSAGE);

	            dlg.dispose();
	            loadSeatsForSuat(maSuatChieu);

	        } catch (Exception ex) {
	            ex.printStackTrace();
	            try {
	                if (con != null) con.rollback();
	            } catch (SQLException rbe) {
	                rbe.printStackTrace();
	            }

	            JOptionPane.showMessageDialog(dlg, "Đặt vé thất bại: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
	        } finally {
	            try { if (psInsertVe != null) psInsertVe.close(); } catch (Exception e) {}
	            try { if (psInsertCT != null) psInsertCT.close(); } catch (Exception e) {}
	            try { if (psUpdateSeat != null) psUpdateSeat.close(); } catch (Exception e) {}
	            try { if (con != null) con.setAutoCommit(true); con.close(); } catch (Exception e) {}
	        }
	    });

	    

	    dlg.add(sp, BorderLayout.CENTER);
	    dlg.add(pSouth, BorderLayout.SOUTH);
	    dlg.setVisible(true);
	    return dlg;
	}
	
	public void getTheLoai(ArrayList<Phim> listPhim, String theLoai) {
		ArrayList<Phim> p = new ArrayList<Phim>();
		for(Phim i : listPhim) {
			if(i.getTheLoai().toLowerCase().contains(theLoai.toLowerCase())) {
				p.add(i);
			}
		}
		refeshTable(p);
	}
	




	
	
	public static void main(String[] args) {
	}
	@Override
	public void mouseClicked(MouseEvent e) {
		Object source = e.getSource();
		if(source.equals(table)) {
			int row = table.getSelectedRow();
			if(row >= 0) {
				String maPhim = table.getValueAt(row, 0).toString();
				loadShowtimesToCombo(maPhim);
			}
		}
	}
	@Override
	public void mousePressed(MouseEvent e) { }
	@Override
	public void mouseReleased(MouseEvent e) { }
	@Override
	public void mouseEntered(MouseEvent e) { }
	@Override
	public void mouseExited(MouseEvent e) { }
	@Override
	public void actionPerformed(ActionEvent e) {
		Object source = e.getSource();
		
		// xử lý click lên các nút ghế 
		for(int i = 0; i < row; i++) {
			for(int j = 0; j < col; j++) {
				if(source.equals(seats[i][j])) {
					JButton btn = seats[i][j];
					
					Color defaultColor = new Color(70, 120, 170);
					Color red = Color.RED;
					if(btn.getBackground().equals(red)) {
						btn.setBackground(defaultColor);
					}
					
					else {
						if (!btn.isEnabled()) return;
						btn.setBackground(Color.RED);
					}
				}
				
			}
		}
		
		// Chọn suất chiếu 
		if (source.equals(comboSuatChieu)) {
		    String selectedSuatItem = (String) comboSuatChieu.getSelectedItem();
		    if (selectedSuatItem == null || selectedSuatItem.startsWith("Không")) {
		        clearSeatSelectionAndResetUI();
		        return;
		    }
		    String maSuat = selectedSuatItem.split(" - ")[0].trim();
		    loadSeatsForSuat(maSuat);
		    return;
		}
		
		if(source.equals(comboTheLoai)) {
			String selectedTheLoai = (String) comboTheLoai.getSelectedItem();
			if (selectedTheLoai == null || selectedTheLoai.startsWith("Không")) {
		        clearSeatSelectionAndResetUI();
		        return;
		    }
			getTheLoai(ds.getList(), selectedTheLoai);
			
		}
		
		//Xử lý đặt vé
		if (source.equals(btnDatVe)) {
		    ArrayList<String> selectedLabels = new ArrayList<>();
		    for (int r = 0; r < row; r++) {
		        for (int c = 0; c < col; c++) {
		            if (seats[r][c].getBackground().equals(Color.RED)) {
		                selectedLabels.add(seats[r][c].getActionCommand());
		            }
		        }
		    }
		    if (selectedLabels.isEmpty()) {
		        JOptionPane.showMessageDialog(this, "Vui lòng chọn ghế trước khi đặt vé.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
		        return;
		    }

		    String selectedSuatItem = (String) comboSuatChieu.getSelectedItem();
		    if (selectedSuatItem == null || selectedSuatItem.startsWith("Không")) {
		        JOptionPane.showMessageDialog(this, "Vui lòng chọn suất chiếu hợp lệ.", "Thông báo", JOptionPane.INFORMATION_MESSAGE);
		        return;
		    }
		    String maSuat = selectedSuatItem.split(" - ")[0].trim();

		    ArrayList<String> selectedMaGhe = new ArrayList<>();
		    try {
		        for (String label : selectedLabels) {
		            String maGheDb = daoGhe.findMaGheByLabel(maSuat, label);
		            if (maGheDb == null) {
		                JOptionPane.showMessageDialog(this,
		                    "Không tìm thấy mã ghế trong cơ sở dữ liệu cho ghế: " + label + " (suất " + maSuat + ")",
		                    "Lỗi dữ liệu", JOptionPane.ERROR_MESSAGE);
		                return;
		            }
		            selectedMaGhe.add(maGheDb);
		        }
		    } catch (Exception ex) {
		        ex.printStackTrace();
		        JOptionPane.showMessageDialog(this, "Lỗi khi truy vấn ghế: " + ex.getMessage(), "Lỗi", JOptionPane.ERROR_MESSAGE);
		        return;
		    }

		    dialogDatVe(selectedMaGhe, maSuat);
		}

	}
}
