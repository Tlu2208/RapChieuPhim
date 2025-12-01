package gui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JToggleButton;
import javax.swing.SwingConstants;

import dao.dao_DoiMatKhau;
import entity.TaiKhoan;

public class GUI_DoiMatKhau extends JFrame implements ActionListener {
	private Box boxChinh, box1, box2, box3;
	private JLabel lblTitle, lblLogo;
	private JPasswordField txtPassword, txtPasswordNew, txtPasswordNewXN;
	private JButton btnRegister;
	private JToggleButton btnTogglePassword, btnTogglePassword1, btnTogglePassword2;
	private JPanel passwordPanel,passwordPanelNew, passwordPanelNewXN;
	TaiKhoan tk;
	dao_DoiMatKhau daoDoiMK;
	public GUI_DoiMatKhau(TaiKhoan tkDangNhap) {
		this.tk = tkDangNhap;
		daoDoiMK = new dao_DoiMatKhau();
		// TODO Auto-generated constructor stub
		boxChinh = new Box(BoxLayout.Y_AXIS);

        // ---------------- PHẦN TRÊN ----------------
	     box1 = new Box(BoxLayout.Y_AXIS);
	        box1.setPreferredSize(new Dimension(500, 50));
	        box1.add(Box.createVerticalGlue());
	        ImageIcon icon = new ImageIcon("img/logo.jpg");
	        Image img = icon.getImage().getScaledInstance(120, 120, Image.SCALE_SMOOTH);
	        lblLogo = new JLabel(new ImageIcon(img));
	        lblLogo.setAlignmentX(Component.CENTER_ALIGNMENT);
	        box1.add(lblLogo);

	        boxChinh.add(box1);

        // ---------------- PHẦN GIỮA ----------------
        box2 = new Box(BoxLayout.Y_AXIS);
        box2.setBorder(BorderFactory.createEmptyBorder(30, 40, 30, 40));

        lblTitle = new JLabel("Đổi mật khẩu", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        box2.add(lblTitle);
        box2.add(Box.createVerticalStrut(10));

        // Panel nhập mật khẩu cũ password
        passwordPanel = new JPanel();
        passwordPanel.setLayout(new BorderLayout());
        passwordPanel.setMaximumSize(new Dimension(400, 50));
        passwordPanel.setBorder(BorderFactory.createTitledBorder("Nhập mật khẩu cũ"));
        
        txtPassword = new JPasswordField();
        txtPassword.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passwordPanel.add(txtPassword, BorderLayout.CENTER);
        
        // Nút toggle ẩn/hiện mật khẩu
        btnTogglePassword = new JToggleButton(new ImageIcon(new ImageIcon("img/eye.jpg").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        btnTogglePassword.setFont(new Font("", Font.PLAIN, 16));
        btnTogglePassword.setPreferredSize(new Dimension(45, 30));
        btnTogglePassword.setFocusPainted(false);
        btnTogglePassword.setBorderPainted(false);
        btnTogglePassword.setContentAreaFilled(false);
        btnTogglePassword.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTogglePassword.addActionListener(this);
        passwordPanel.add(btnTogglePassword, BorderLayout.EAST);
        
     // Panel nhập mật khẩu mới passwordNew
        passwordPanelNew = new JPanel();
        passwordPanelNew.setLayout(new BorderLayout());
        passwordPanelNew.setMaximumSize(new Dimension(400, 50));
        passwordPanelNew.setBorder(BorderFactory.createTitledBorder("Nhập mật khẩu mới"));
        
        txtPasswordNew = new JPasswordField();
        txtPasswordNew.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passwordPanelNew.add(txtPasswordNew, BorderLayout.CENTER);
        // Nút toggle ẩn/hiện mật khẩu
        btnTogglePassword1 = new JToggleButton(new ImageIcon(new ImageIcon("img/eye.jpg").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        btnTogglePassword1.setFont(new Font("", Font.PLAIN, 16));
        btnTogglePassword1.setPreferredSize(new Dimension(45, 30));
        btnTogglePassword1.setFocusPainted(false);
        btnTogglePassword1.setBorderPainted(false);
        btnTogglePassword1.setContentAreaFilled(false);
        btnTogglePassword1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTogglePassword1.addActionListener(this);
        passwordPanelNew.add(btnTogglePassword1, BorderLayout.EAST);
        
     // Panel xác nhận mật khẩu mới passwordNewXN
        passwordPanelNewXN = new JPanel();
        passwordPanelNewXN.setLayout(new BorderLayout());
        passwordPanelNewXN.setMaximumSize(new Dimension(400, 50));
        passwordPanelNewXN.setBorder(BorderFactory.createTitledBorder("Xác nhận mật khẩu mới"));
        
        txtPasswordNewXN = new JPasswordField();
        txtPasswordNewXN.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        passwordPanelNewXN.add(txtPasswordNewXN, BorderLayout.CENTER);
        // Nút toggle ẩn/hiện mật khẩu
        btnTogglePassword2 = new JToggleButton(new ImageIcon(new ImageIcon("img/eye.jpg").getImage().getScaledInstance(20, 20, Image.SCALE_SMOOTH)));
        btnTogglePassword2.setFont(new Font("", Font.PLAIN, 16));
        btnTogglePassword2.setPreferredSize(new Dimension(45, 30));
        btnTogglePassword2.setFocusPainted(false);
        btnTogglePassword2.setBorderPainted(false);
        btnTogglePassword2.setContentAreaFilled(false);
        btnTogglePassword2.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnTogglePassword2.addActionListener(this);
        passwordPanelNewXN.add(btnTogglePassword2, BorderLayout.EAST);
        
        box2.add(passwordPanel);
        box2.add(Box.createVerticalStrut(10));
        box2.add(passwordPanelNew);
        box2.add(Box.createVerticalStrut(10));
        box2.add(passwordPanelNewXN);
        box2.add(Box.createVerticalStrut(10));
        
        btnRegister = new JButton("ĐỔI MẬT KHẨU");
        btnRegister.setAlignmentX(Component.CENTER_ALIGNMENT);
        btnRegister.setBackground(new Color(0, 32, 96));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFocusPainted(false);
        btnRegister.setMaximumSize(new Dimension(400, 50));
        btnRegister.addActionListener(this);
        box2.add(btnRegister);
        box2.add(Box.createVerticalStrut(15));

        boxChinh.add(box2);

        // ---------------- PHẦN DƯỚI ----------------
        box3 = new Box(BoxLayout.Y_AXIS);
        box3.setPreferredSize(new Dimension(500, 50));
        box3.add(Box.createVerticalGlue());
        boxChinh.add(box3);

        add(boxChinh, BorderLayout.CENTER);
        setSize(450, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // chỉ đóng cửa sổ này
        setVisible(true);
	}
//	public static void main(String[] args) {
//		new GUI_DoiMatKhau(TaiKhoan tkDangNhap);
//	}
	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		 if (btnTogglePassword.isSelected()) {
             txtPassword.setEchoChar((char) 0); // Hiện mật khẩu
         } else {
             txtPassword.setEchoChar('•'); // Ẩn mật khẩu
         }
		 if (btnTogglePassword1.isSelected()) {
             txtPasswordNew.setEchoChar((char) 0); // Hiện mật khẩu
         } else {
             txtPasswordNew.setEchoChar('•'); // Ẩn mật khẩu
         }
		 if (btnTogglePassword2.isSelected()) {
             txtPasswordNewXN.setEchoChar((char) 0); // Hiện mật khẩu
         } else {
             txtPasswordNewXN.setEchoChar('•'); // Ẩn mật khẩu
         }
		 if(e.getSource()==btnRegister) {
			 handleDoiMatKhau();
		 }
	}
	private void handleDoiMatKhau() {
        String mkCu = new String(txtPassword.getPassword()).trim();
        String mkMoi = new String(txtPasswordNew.getPassword()).trim();
        String mkXacNhan = new String(txtPasswordNewXN.getPassword()).trim();

        // ===== VALIDATE =====
        if (mkCu.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu cũ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPassword.requestFocus();
            return;
        }

        if (mkMoi.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng nhập mật khẩu mới!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPasswordNew.requestFocus();
            return;
        }

        if (mkXacNhan.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Vui lòng xác nhận mật khẩu mới!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPasswordNewXN.requestFocus();
            return;
        }

        // Kiểm tra mật khẩu cũ có đúng không
        if (!daoDoiMK.kiemTraMatKhauCu(tk.getEmail(), mkCu)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu cũ không đúng!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPassword.setText("");
            txtPassword.requestFocus();
            return;
        }

        // Kiểm tra mật khẩu mới và xác nhận có khớp không
        if (!mkMoi.equals(mkXacNhan)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu mới và xác nhận không khớp!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPasswordNew.setText("");
            txtPasswordNewXN.setText("");
            txtPasswordNew.requestFocus();
            return;
        }

        // Kiểm tra mật khẩu mới có giống mật khẩu cũ không
        if (mkCu.equals(mkMoi)) {
            JOptionPane.showMessageDialog(this, "Mật khẩu mới không được giống mật khẩu cũ!", "Lỗi", JOptionPane.ERROR_MESSAGE);
            txtPasswordNew.setText("");
            txtPasswordNewXN.setText("");
            txtPasswordNew.requestFocus();
            return;
        }

        // ===== CẬP NHẬT DATABASE =====
        if (daoDoiMK.doiMatKhau(tk.getEmail(), mkMoi)) {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thành công!", "Thành công", JOptionPane.INFORMATION_MESSAGE);

            // Cập nhật mật khẩu mới vào object tài khoản đang đăng nhập
            tk.setMatKhau(mkXacNhan);

            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Đổi mật khẩu thất bại!", "Lỗi", JOptionPane.ERROR_MESSAGE);
        }
	}
}
