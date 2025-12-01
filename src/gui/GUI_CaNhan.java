package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.io.IOException;
import java.sql.Date;
import java.text.SimpleDateFormat;

import javax.swing.*;

import dao.dao_NhanVien;
import entity.NhanVien;
import entity.TaiKhoan;

public class GUI_CaNhan extends JPanel implements MouseListener, ActionListener{
	private JPanel north, center, west, pnlheader, pnlcenter, pnlfooter;
	private JButton btnTrangChu, btnPhim, btnXuatChieu, btnHoaDon, btnThongKe, btnCaNhan, btnCapNhat;
	private JLabel lblTitle,lblThongTinCaNhan;
	private JLabel lblHoTen, lblNgaySinh, lblEmail, lblSDT, lblMatKhau, lblGioiTinh, lblavatar, lblgmail, lblmk, lblDoiMK, lbldx, lblDangxuat;
	private JTextField txtHoTen, txtNgaySinh, txtSDT, txtEmail;

	private JPasswordField txtMatKhau;
	private JButton  btnThayDoiMatKhau;
	private Box Boxavatar, Boxcenter ,Box0, Box1, Box2,Box3, Box4, Boxfooter, Boxfooter1, Boxfooter2;
	private JRadioButton rbtNam,rbtNu;
	private ButtonGroup groupGT;
	public dao_NhanVien dnv;
	public TaiKhoan tk;
	private String maNV;
	public String mail;

	public GUI_CaNhan(TaiKhoan tk) throws IOException {
		setLayout(new BorderLayout());
		setSize(1000, 700);
		this.tk = tk;
		dnv = new dao_NhanVien();
		// Khởi tạo center panel
		center = new JPanel();
		center.setLayout(new BorderLayout());
		pnlheader = new JPanel();
		pnlheader.setLayout(new FlowLayout(FlowLayout.LEFT,10,10));
		
		Boxavatar = new Box(BoxLayout.Y_AXIS);
		ImageIcon avatar = new ImageIcon("img/avatar.png");
		Image img = avatar.getImage().getScaledInstance(40, 40, Image.SCALE_SMOOTH);
		lblavatar = new JLabel(new ImageIcon(img));
		lblavatar.setAlignmentX(Component.LEFT_ALIGNMENT);
		lblgmail = new JLabel(tk.getEmail());
		//tạo đường kẻ ngang
		JSeparator separator = new JSeparator(SwingConstants.HORIZONTAL);
		separator.setForeground(Color.LIGHT_GRAY); // màu xám nhẹ
		separator.setPreferredSize(new Dimension(900, 3)); // chiều dài, độ dày
		Boxavatar.add(lblavatar);
		Boxavatar.add(Box.createVerticalStrut(5));
		Boxavatar.add(lblgmail);
		Boxavatar.add(Box.createVerticalStrut(10));
		Boxavatar.add(separator);
		pnlheader.add(Boxavatar);
		
		pnlcenter = new JPanel();
		pnlcenter.setLayout(new BorderLayout());
	
		Boxcenter = new Box(BoxLayout.Y_AXIS);
		Box0 = new Box(BoxLayout.X_AXIS);
		Box0.add(lblThongTinCaNhan = new JLabel("Thông tin cá nhân"));
		lblThongTinCaNhan.setFont(new Font("Arial", Font.BOLD, 25));
		lblThongTinCaNhan.setForeground(Color.BLUE);
		Box1 = new Box(BoxLayout.X_AXIS);
		Box1.add(lblHoTen = new JLabel("Họ tên: "));
		Box1.add(Box.createHorizontalStrut(10));
		Box1.add(txtHoTen = new JTextField(10));
		Box1.add(Box.createHorizontalStrut(20));
		Box1.add(lblNgaySinh = new JLabel("Ngày sinh(dmy):"));
		Box1.add(Box.createHorizontalStrut(10));
		Box1.add(txtNgaySinh = new JTextField(10));
		
		Box2 = new Box(BoxLayout.X_AXIS);
		Box2.add(lblEmail = new JLabel("Email :  "));
		Box2.add(Box.createHorizontalStrut(10));
		Box2.add(txtEmail = new JTextField(tk.getEmail()));
		txtEmail.setEditable(false);
		Box2.add(Box.createHorizontalStrut(20));
		Box2.add(lblSDT = new JLabel("Số điện thoại: "));
		Box2.add(Box.createHorizontalStrut(10));
		Box2.add(txtSDT = new JTextField(10));
		
		Box3 = new Box(BoxLayout.X_AXIS);
		rbtNam = new JRadioButton("Nam");
		rbtNu = new JRadioButton("Nữ");
		groupGT = new ButtonGroup();
		groupGT.add(rbtNam);
		groupGT.add(rbtNu);
		Box3.add(rbtNam);
		Box3.add(rbtNu);
		Box3.add(Box.createHorizontalStrut(400));
		Box3.add(lblMatKhau = new JLabel("Mật khẩu(mk): "));
		Box3.add(Box.createHorizontalStrut(10));
		Box3.add(txtMatKhau = new JPasswordField(tk.getMatKhau()));
		txtMatKhau.setEditable(false);
		Box3.add(Box.createHorizontalStrut(20));
		
		Box4 = new Box(BoxLayout.X_AXIS);
		Box4.add(Box.createHorizontalGlue());
		Box4.add(btnCapNhat = new JButton("Cập nhật"));
		Box4.add(Box.createHorizontalStrut(20));
		btnCapNhat.setBackground(Color.ORANGE);
		btnCapNhat.setFocusPainted(false); // loại bỏ viền focus mặc định
		btnCapNhat.addActionListener(this);
		
		Boxcenter.add(Box0);
		Boxcenter.add(Box.createVerticalStrut(20));
		Boxcenter.add(Box1);
		Boxcenter.add(Box.createVerticalStrut(20));
		Boxcenter.add(Box2);
		Boxcenter.add(Box.createVerticalStrut(20));
		Boxcenter.add(Box3);
		Boxcenter.add(Box.createVerticalStrut(20));
		Boxcenter.add(Box4);
		pnlcenter.add(Boxcenter, BorderLayout.NORTH);
		
		pnlfooter = new JPanel();
		pnlfooter.setLayout(new BorderLayout()); 
		// 1. Tạo Box chính
		Box Boxfooter = new Box(BoxLayout.Y_AXIS);

		// 2. Tạo đường kẻ ngang trên "Đổi mật khẩu"
		JSeparator sepTop = new JSeparator(SwingConstants.HORIZONTAL);
		sepTop.setForeground(Color.LIGHT_GRAY); // màu xám nhẹ
		sepTop.setPreferredSize(new Dimension(900, 3)); // chiều dài, độ dày
		Boxfooter.add(sepTop);
		Boxfooter.add(Box.createVerticalStrut(10)); // khoảng cách

		// 3. Box chứa "Đổi mật khẩu"
		Box Boxfooter1 = new Box(BoxLayout.X_AXIS);
		ImageIcon doimk = new ImageIcon("img/Doimk.png");
		Image imgmk = doimk.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		JLabel lblmk = new JLabel(new ImageIcon(imgmk));
		lblmk.setAlignmentY(Component.CENTER_ALIGNMENT);
		lblDoiMK = new JLabel("Đổi mật khẩu");
		lblDoiMK.setFont(new Font("Arial", Font.BOLD, 16));
		lblDoiMK.setAlignmentY(Component.CENTER_ALIGNMENT);
		lblDoiMK.addMouseListener(this);
		Boxfooter1.add(lblmk);
		Boxfooter1.add(Box.createHorizontalStrut(10));
		Boxfooter1.add(lblDoiMK);
		Boxfooter1.add(Box.createHorizontalGlue());
		Boxfooter.add(Boxfooter1);

		// 4. Đường kẻ phân tách giữa "Đổi mật khẩu" và "Đăng xuất"
		Boxfooter.add(Box.createVerticalStrut(10));
		JSeparator sepMiddle = new JSeparator(SwingConstants.HORIZONTAL);
		sepMiddle.setForeground(Color.LIGHT_GRAY); // màu xám nhẹ
		sepMiddle.setPreferredSize(new Dimension(900, 3)); // chiều dài, độ dày
		Boxfooter.add(sepMiddle);
		Boxfooter.add(Box.createVerticalStrut(10));

		// 5. Box chứa "Đăng xuất"
		Box Boxfooter2 = new Box(BoxLayout.X_AXIS);
		ImageIcon dangxuat = new ImageIcon("img/Dangxuat.png");
		Image imgdx = dangxuat.getImage().getScaledInstance(30, 30, Image.SCALE_SMOOTH);
		JLabel lbldx = new JLabel(new ImageIcon(imgdx));
		lbldx.setAlignmentY(Component.CENTER_ALIGNMENT);
		lblDangxuat = new JLabel("Đăng xuất");
		lblDangxuat.setFont(new Font("Arial", Font.BOLD, 16));
		lblDangxuat.setAlignmentY(Component.CENTER_ALIGNMENT);
		lblDangxuat.addMouseListener(this);
		Boxfooter2.add(lbldx);
		Boxfooter2.add(Box.createHorizontalStrut(10));
		Boxfooter2.add(lblDangxuat);
		Boxfooter2.add(Box.createHorizontalGlue());
		Boxfooter.add(Boxfooter2);

		// 6. Thêm Boxfooter vào pnlfooter
		pnlfooter.add(Boxfooter, BorderLayout.CENTER);

		
		center.add(pnlheader, BorderLayout.NORTH);
		center.add(pnlcenter, BorderLayout.CENTER);
		center.add(pnlfooter, BorderLayout.SOUTH);
		
		add(center, BorderLayout.CENTER);
		loadDuLieu();
		mail = txtEmail.getText();
	}
	private void styleButton(JButton button) {
	    button.setMaximumSize(new Dimension(150, 40)); // Giới hạn chiều rộng
	    button.setAlignmentX(Component.CENTER_ALIGNMENT); // Căn giữa
	    button.setBackground(new Color(19, 15, 55));
	    button.setForeground(Color.WHITE);
	    button.setBorderPainted(false);
	    button.setFocusPainted(false);
	}

//	public static void main(String[] args) {
//		try {
//			new GUI_CaNhan(TaiKhoan );
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//	}


  @Override
    public void mouseClicked(MouseEvent e) {
        if (e.getSource() == lblDoiMK) {
            new GUI_DoiMatKhau(tk);
        }
        if(e.getSource()==lblDangxuat) {
        	int op = JOptionPane.showConfirmDialog(this, "Bạn có muốn đăng xuất không?","Xác nhận đăng xuất",JOptionPane.YES_NO_OPTION);
        	if(op == JOptionPane.YES_OPTION) {
        	Home home = (Home) SwingUtilities.getWindowAncestor(this);
        	home.dispose();   // đóng Home
        	new GUI_DangNhap();  // mở JFrame đăng nhập mới
        	}
        }
    }
	@Override
	public void mousePressed(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseReleased(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseEntered(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mouseExited(MouseEvent e) {
		// TODO Auto-generated method stub
		
	}


	@Override
	public void actionPerformed(ActionEvent e) {
	    if (e.getSource() == btnCapNhat) {
	        String hoTen = txtHoTen.getText().trim();
	        String ngaySinhStr = txtNgaySinh.getText().trim();
	        String email = txtEmail.getText().trim();
	        String sdt = txtSDT.getText().trim();
	        String gioiTinh = rbtNam.isSelected() ? "Nam" : (rbtNu.isSelected() ? "Nữ" : "");

	        if (hoTen.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Họ tên không được để trống!");
	            return;
	        }
	        if (!hoTen.matches("^[A-ZÀ-Ỹ][a-zà-ỹ]+( [A-ZÀ-Ỹ][a-zà-ỹ]+)*$")) {
	            JOptionPane.showMessageDialog(this, "Họ tên phải có ít nhất 1 chữ và viết hoa chữ cái đầu");
	            return;
	        }
	        if (ngaySinhStr.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Ngày sinh không được để trống");
	            return;
	        }
	        if (!ngaySinhStr.matches("\\d{2}/\\d{2}/\\d{4}")) {
	            JOptionPane.showMessageDialog(this, "Ngày sinh phải theo định dạng dd/MM/yyyy!");
	            return;
	        }
	        if (sdt.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Số điện thoại không được để trống");
	            return;
	        }
	        if (!sdt.matches("^[0]\\d{9}$")) {
	            JOptionPane.showMessageDialog(this, "Số điện thoại bắt đầu bằng 0 gồm 10 số và không bao gồm chứ cái");
	            return;
	        }
	        if (gioiTinh.isEmpty()) {
	            JOptionPane.showMessageDialog(this, "Vui lòng chọn giới tính!");
	            return;
	        }

	        try {
	            java.util.Date parsedDate = new java.text.SimpleDateFormat("dd/MM/yyyy").parse(ngaySinhStr);
	            java.sql.Date sqlDate = new java.sql.Date(parsedDate.getTime());

	            // Tạo object NhanVien mà không cần maNV (tự phát sinh)
	            NhanVien nv = new NhanVien();
	            nv.setEmail("NV01");
	            nv.setHoTen(hoTen);
	            nv.setNgaySinh(sqlDate);
	            nv.setGioiTinh(gioiTinh);
	            nv.setEmail(email);
	            nv.setSdt(sdt);

	            boolean updated = dnv.luuNhanVien(nv);
	            if (updated) {
	                JOptionPane.showMessageDialog(this, "Cập nhật thông tin thành công!");
	                // Reload dữ liệu sau khi cập nhật
	                 loadDuLieu();
	            } else {
	                JOptionPane.showMessageDialog(this, "Cập nhật thất bại!");
	            }

	        } catch (Exception ex) {
	            ex.printStackTrace();
	            JOptionPane.showMessageDialog(this, "Lỗi khi xử lý ngày sinh!");
	        }
	    }
	}
	private void loadDuLieu() {
		NhanVien nv = dnv.layThongTinNhanVienTheoEmail(tk.getEmail());
		
		if (nv != null) {
			// Lưu lại maNV
			this.maNV = nv.getMaNV();
			
			txtHoTen.setText(nv.getHoTen() != null ? nv.getHoTen() : "");
			txtSDT.setText(nv.getSdt() != null ? nv.getSdt() : "");
			
			// Format ngày sinh
			if (nv.getNgaySinh() != null) {
				SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
				txtNgaySinh.setText(sdf.format(nv.getNgaySinh()));
			}
			
			// Set giới tính
			if (nv.getGioiTinh() != null) {
				if (nv.getGioiTinh().equals("Nam")) {
					rbtNam.setSelected(true);
				} else if (nv.getGioiTinh().equals("Nữ")) {
					rbtNu.setSelected(true);
				}
			}
		} else {
			// Lần đầu đăng nhập - chưa có dữ liệu
			txtHoTen.setText("");
			txtSDT.setText("");
			txtNgaySinh.setText("");
			rbtNam.setSelected(false);
			rbtNu.setSelected(false);
		}
	}
	
	public String getmail() {
		return mail;
	}

}