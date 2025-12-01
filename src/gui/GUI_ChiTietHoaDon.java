package gui;

import java.awt.*;
import java.awt.event.*;
import java.time.LocalDateTime;
import java.util.ArrayList;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import dao.DSKhachHang;
import dao.dao_ChiTietHoaDon;
import dao.dao_GheNgoi;
import dao.dao_HoaDon;
import dao.dao_NhanVien;
import dao.dao_VePhim;
import entity.ChiTietHoaDon;
import entity.HoaDon;
import entity.VePhim;

public class GUI_ChiTietHoaDon extends JFrame implements ActionListener {

    private JLabel lblMaHD, lblKH, lblSuatChieu, lblNV, lblNgayLap, lblTongTien;
    private JTextField txtMaHD, txtKH, txtSuatChieu, txtNV, txtNgayLap, txtTongTien;
    private JTable tableVe;
    private JButton btnIn, btnDong;
    private DefaultTableModel modelVe;
    
    public dao_NhanVien dsNhanVien;
    public DSKhachHang dsKhachHang;
    public dao_ChiTietHoaDon dsCTHoaDon;
    public dao_HoaDon dsHoaDon;
    public dao_GheNgoi dsGhe;
    public dao_VePhim dsVePhim;

    public GUI_ChiTietHoaDon(String maHD) {
    	
    	dsNhanVien = new dao_NhanVien();
    	dsKhachHang = new DSKhachHang();
    	dsCTHoaDon = new dao_ChiTietHoaDon();
    	dsGhe = new dao_GheNgoi();
    	dsHoaDon = new dao_HoaDon(dsNhanVien, dsKhachHang);
    	dsVePhim = new dao_VePhim();
        setTitle("Chi tiết hóa đơn");
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        // ======= Panel thông tin chung =======
        JPanel pnlThongTin = new JPanel(new GridLayout(3, 4, 10, 10));
        pnlThongTin.setBorder(BorderFactory.createTitledBorder("Thông tin hóa đơn"));
        lblMaHD = new JLabel("Mã hóa đơn:");
        lblKH = new JLabel("Khách hàng:");
        lblSuatChieu = new JLabel("Suất chiếu:");
        lblNV = new JLabel("Nhân viên lập:");
        lblNgayLap = new JLabel("Ngày lập:");
        lblTongTien = new JLabel("Tổng tiền:");

        txtMaHD = new JTextField(maHD);
        txtKH = new JTextField(10);
        txtSuatChieu = new JTextField(10);
        txtNV = new JTextField(10);
        txtNgayLap = new JTextField(10);
        txtTongTien = new JTextField(10);

        // Không cho sửa
        for (JTextField txt : new JTextField[]{txtMaHD, txtKH, txtSuatChieu, txtNV, txtNgayLap, txtTongTien}) {
            txt.setEditable(false);
        }

        pnlThongTin.add(lblMaHD); pnlThongTin.add(txtMaHD);
        pnlThongTin.add(lblKH); pnlThongTin.add(txtKH);
        pnlThongTin.add(lblSuatChieu); pnlThongTin.add(txtSuatChieu);
        pnlThongTin.add(lblNV); pnlThongTin.add(txtNV);
        pnlThongTin.add(lblNgayLap); pnlThongTin.add(txtNgayLap);
        pnlThongTin.add(lblTongTien); pnlThongTin.add(txtTongTien);

        // ======= Bảng danh sách vé =======
        String[] header = {"Mã vé", "Ghế", "Giá vé"};
        modelVe = new DefaultTableModel(header, 0);
        tableVe = new JTable(modelVe);
        JScrollPane scroll = new JScrollPane(tableVe);
        scroll.setBorder(BorderFactory.createTitledBorder("Danh sách vé"));

        // Thêm dữ liệu mẫu

        // ======= Panel nút =======
        JPanel pnlNut = new JPanel();
        btnIn = new JButton("In hóa đơn");
        btnDong = new JButton("Đóng");
        btnIn.addActionListener(this);
        btnDong.addActionListener(this);
        pnlNut.add(btnIn);
        pnlNut.add(btnDong);

        // ======= Thêm vào giao diện =======
        add(pnlThongTin, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);
        add(pnlNut, BorderLayout.SOUTH);
        
        showHoaDon(maHD);
        setVisible(true);
    }
    
    public void showHoaDon(String maHD) {
    	HoaDon hd = dsHoaDon.getByMaHD(maHD);
    	String tenKH = hd.getKhachHang().getTenKH();
    	ArrayList<ChiTietHoaDon> dsCT = dsCTHoaDon.getCTHoaDon(maHD);
    	ArrayList<String> maVes = new ArrayList<String>();
    	for(ChiTietHoaDon i : dsCT)
    		maVes.add(i.getMaVe());
    	VePhim ve = dsVePhim.getVe(maVes.getFirst());
    	String suatChieu = ve.getMaSuatChieu();
    	String tenNV = hd.getNhanVien().getHoTen();
    	LocalDateTime ngay = hd.getNgayLap();
    	int tongTien = hd.getTongTien();
    	txtKH.setText(tenKH);
    	txtNV.setText(tenNV);
    	txtSuatChieu.setText(suatChieu);
    	txtNgayLap.setText(String.valueOf(ngay));
    	txtTongTien.setText(String.valueOf(tongTien));
    	
    	for(ChiTietHoaDon i : dsCT) {
    		VePhim v = dsVePhim.getVe(i.getMaVe());
    		String maGhe = v.getMaGhe();
    		modelVe.addRow(new Object[] {
    				i.getMaVe(),
    				maGhe,
    				i.getThanhTien()
    		});
    	}
    	
    }


	@Override
    public void actionPerformed(ActionEvent e) {
        Object o = e.getSource();
        if (o.equals(btnDong)) {
            dispose();
        } 
        if (o.equals(btnIn)) {
            JOptionPane.showMessageDialog(this, "In hóa đơn thành công!");
        }
    }

    public static void main(String[] args) {
        new GUI_ChiTietHoaDon("HD001");
    }
}
